# Use Eclipse Temurin for Java 21 (Stable and verified)
FROM eclipse-temurin:21-jdk-jammy
# Set the working directory
WORKDIR /app
# Copy the compiled JAR file into the container
COPY target/evaluator-0.0.1-SNAPSHOT.jar app.jar
# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
