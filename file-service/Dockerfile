FROM openjdk:21-jdk-slim

WORKDIR /app

COPY target/file-service-1.0.0.jar app.jar

EXPOSE 8087

ENTRYPOINT ["java", "-jar", "app.jar"]
