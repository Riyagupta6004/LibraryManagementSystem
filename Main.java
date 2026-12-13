
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;

public class Main {

    private static final Library library = new Library();

    public static void main(String[] args) throws IOException {

        String portValue = System.getenv("PORT");
        int port = 8080;

        if (portValue != null) {
            try {
                port = Integer.parseInt(portValue);
            } catch (NumberFormatException e) {
                port = 8080;
            }
        }

        HttpServer server = HttpServer.create(
                new InetSocketAddress("0.0.0.0", port), 0);

        server.createContext("/", Main::handleRequest);
        server.setExecutor(Executors.newFixedThreadPool(10));
        server.start();

        System.out.println("Library Server running on port " + port);
    }

    private static void handleRequest(HttpExchange exchange)
            throws IOException {

        String path = exchange.getRequestURI().getPath();
        String method = exchange.getRequestMethod();

        try {

            if (path.equals("/") && method.equals("GET")) {

                byte[] html = Files.readAllBytes(Path.of("index.html"));

                exchange.getResponseHeaders().set(
                        "Content-Type", "text/html; charset=UTF-8");

                exchange.sendResponseHeaders(200, html.length);

                try (OutputStream out = exchange.getResponseBody()) {
                    out.write(html);
                }

            } else if (path.equals("/api/books") && method.equals("GET")) {

                sendJson(exchange, 200, library.getBooksJson());

            } else if (path.equals("/api/books") && method.equals("POST")) {

                Map<String, String> data = readForm(exchange);

                Book book = new Book(
                        data.get("id"),
                        data.get("title"),
                        data.get("author"),
                        data.get("category")
                );

                library.addBook(book);

                sendJson(exchange, 201,
                        "{\"message\":\"Book added successfully.\"}");

            } else if (path.startsWith("/api/books/")
                    && method.equals("PUT")) {

                String id = decode(
                        path.substring("/api/books/".length()));

                Map<String, String> data = readForm(exchange);

                library.updateBook(
                        id,
                        data.get("title"),
                        data.get("author"),
                        data.get("category")
                );

                sendJson(exchange, 200,
                        "{\"message\":\"Book updated successfully.\"}");

            } else if (path.startsWith("/api/books/")
                    && method.equals("DELETE")) {

                String id = decode(
                        path.substring("/api/books/".length()));

                library.deleteBook(id);

                sendJson(exchange, 200,
                        "{\"message\":\"Book deleted successfully.\"}");

            } else if (path.equals("/api/issue")
                    && method.equals("POST")) {

                Map<String, String> data = readForm(exchange);

                library.issueBook(
                        data.get("bookId"),
                        data.get("studentName"),
                        data.get("studentId")
                );

                sendJson(exchange, 200,
                        "{\"message\":\"Book issued successfully.\"}");

            } else if (path.equals("/api/return")
                    && method.equals("POST")) {

                Map<String, String> data = readForm(exchange);

                library.returnBook(data.get("bookId"));

                sendJson(exchange, 200,
                        "{\"message\":\"Book returned successfully.\"}");

            } else {

                sendJson(exchange, 404,
                        "{\"error\":\"Page not found.\"}");
            }

        } catch (IllegalArgumentException e) {

            sendJson(exchange, 400,
                    "{\"error\":\"" + escape(e.getMessage()) + "\"}");

        } catch (Exception e) {

            e.printStackTrace();

            sendJson(exchange, 500,
                    "{\"error\":\"Something went wrong.\"}");
        }
    }

    private static Map<String, String> readForm(
            HttpExchange exchange) throws IOException {

        String body = new String(
                exchange.getRequestBody().readAllBytes(),
                StandardCharsets.UTF_8);

        Map<String, String> data = new HashMap<>();

        for (String pair : body.split("&")) {

            String[] parts = pair.split("=", 2);

            String key = decode(parts[0]);

            String value = parts.length > 1
                    ? decode(parts[1]) : "";

            data.put(key, value);
        }

        return data;
    }

    private static String decode(String value) {
        return URLDecoder.decode(value, StandardCharsets.UTF_8);
    }

    private static String escape(String value) {
        return value.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }

    private static void sendJson(
            HttpExchange exchange, int status, String json)
            throws IOException {

        byte[] response = json.getBytes(StandardCharsets.UTF_8);

        exchange.getResponseHeaders().set(
                "Content-Type", "application/json; charset=UTF-8");

        exchange.sendResponseHeaders(status, response.length);

        try (OutputStream out = exchange.getResponseBody()) {
            out.write(response);
        }
    }
}

// Book class represents an individual book.
class Book {

    private final String id;
    private String title;
    private String author;
    private String category;

    private boolean issued;
    private String studentName;
    private String studentId;
    private String issueDate;

    public Book(String id, String title,
                String author, String category) {

        this.id = validate(id, "Book ID");
        this.title = validate(title, "Title");
        this.author = validate(author, "Author");
        this.category = validate(category, "Category");

        this.issued = false;
    }

    private String validate(String value, String field) {

        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    field + " is required.");
        }

        if (value.trim().length() > 100) {
            throw new IllegalArgumentException(
                    field + " cannot exceed 100 characters.");
        }

        return value.trim();
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    public boolean isIssued() {
        return issued;
    }

    public void update(String title, String author,
                       String category) {

        this.title = validate(title, "Title");
        this.author = validate(author, "Author");
        this.category = validate(category, "Category");
    }

    public void issue(String name, String studentNumber) {

        if (issued) {
            throw new IllegalArgumentException(
                    "Book is already issued.");
        }

        studentName = validate(name, "Student name");
        studentId = validate(studentNumber, "Student ID");

        issueDate = LocalDate.now().toString();
        issued = true;
    }

    public void returnBook() {

        if (!issued) {
            throw new IllegalArgumentException(
                    "Book is already available.");
        }

        issued = false;
        studentName = null;
        studentId = null;
        issueDate = null;
    }

    public String toJson() {

        return "{"
                + "\"id\":\"" + escapeJson(id) + "\","
                + "\"title\":\"" + escapeJson(title) + "\","
                + "\"author\":\"" + escapeJson(author) + "\","
                + "\"category\":\"" + escapeJson(category) + "\","
                + "\"issued\":" + issued
                + "}";
    }

    private String escapeJson(String value) {
        return value.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n");
    }
}

// Library class manages all books using ArrayList.
class Library {

    private final List<Book> books = new ArrayList<>();

    public synchronized void addBook(Book book) {

        if (findBook(book.getId()) != null) {
            throw new IllegalArgumentException(
                    "Duplicate Book ID is not allowed.");
        }

        books.add(book);
    }

    public synchronized void updateBook(
            String id, String title,
            String author, String category) {

        Book book = getBook(id);

        book.update(title, author, category);
    }

    public synchronized void deleteBook(String id) {

        Book book = getBook(id);

        if (book.isIssued()) {
            throw new IllegalArgumentException(
                    "Return the book before deleting it.");
        }

        books.remove(book);
    }

    public synchronized void issueBook(
            String id, String studentName, String studentId) {

        getBook(id).issue(studentName, studentId);
    }

    public synchronized void returnBook(String id) {

        getBook(id).returnBook();
    }

    private Book getBook(String id) {

        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Book ID is required.");
        }

        Book book = findBook(id);

        if (book == null) {
            throw new IllegalArgumentException(
                    "Book not found.");
        }

        return book;
    }

    private Book findBook(String id) {

        for (Book book : books) {

            if (book.getId().equalsIgnoreCase(id.trim())) {
                return book;
            }
        }

        return null;
    }

    public synchronized String getBooksJson() {

        StringBuilder json =
                new StringBuilder("{\"books\":[");

        for (int i = 0; i < books.size(); i++) {

            if (i > 0) {
                json.append(",");
            }

            json.append(books.get(i).toJson());
        }

        json.append("]}");

        return json.toString();
    }
}
