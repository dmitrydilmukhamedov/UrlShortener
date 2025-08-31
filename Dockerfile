# Use a lightweight OpenJDK image
FROM openjdk:17-jdk-slim

# Set working directory
WORKDIR /app

# Copy Gradle wrapper and project files
COPY gradlew .
COPY gradle ./gradle
COPY build.gradle settings.gradle ./
COPY src ./src

# Make Gradle wrapper executable
RUN chmod +x ./gradlew

# Build the project
RUN ./gradlew clean build -x test

# Expose port
EXPOSE 8080

# Run the Spring Boot JAR
ENTRYPOINT ["java", "-jar", "build/libs/url-shortener-0.0.1-SNAPSHOT.jar"]
