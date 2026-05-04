# Use Java 17 base image
FROM eclipse-temurin:17-jdk

# Set working directory
WORKDIR /app

# Copy jar file
COPY target/*.jar app.jar

# Expose port (Render uses 10000)
EXPOSE 10000

# Run the application
CMD ["java", "-jar", "app.jar"]