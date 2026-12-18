FROM eclipse-temurin:8-jre

WORKDIR /app

COPY target/firstiaa-1.0-SNAPSHOT.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]