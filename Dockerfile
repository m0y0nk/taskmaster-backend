# Use a lightweight Java runtime
FROM eclipse-temurin:21-jdk-alpine

# Set the working folder inside the container
WORKDIR /app

# Copy the built jar file into the container
COPY target/taskmaster-backend.jar app.jar

# Open port 8080
EXPOSE 8080

# Command to run the app
ENTRYPOINT ["java", "-jar", "app.jar"]