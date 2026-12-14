# Base Image with Java 21 runtime
FROM eclipse-temurin:21-jre

# Set the working directory
WORKDIR /app

# Copy the executable JAR
COPY target/springdemo-0.0.1-SNAPSHOT.jar app.jar

# Run the application as a non-root user
USER 10001:10001

# Set the default Spring profile
ENV SPRING_PROFILES_ACTIVE=prod

# Document the application port
EXPOSE 8080

# Start the Spring Boot application
ENTRYPOINT ["java", "-jar", "app.jar"]