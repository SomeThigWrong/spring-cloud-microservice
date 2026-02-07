FROM openjdk:21-jdk-slim

WORKDIR /app

COPY target/redis-service-1.0.0.jar app.jar

EXPOSE 8089

ENTRYPOINT ["java", "-jar", "app.jar"]
