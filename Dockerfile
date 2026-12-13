
# Use Java 17 as the base image
FROM eclipse-temurin:17-jdk

# Set working directory inside container
WORKDIR /app

# Copy Java backend file
COPY Main.java .

# Copy frontend HTML file
COPY index.html .

# Compile Java application
RUN javac --add-modules jdk.httpserver Main.java

# Default application port
ENV PORT=8080

# Expose application port
EXPOSE 8080

# Start Java HTTP Server
CMD ["sh", "-c", "java --add-modules jdk.httpserver Main"]
