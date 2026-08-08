FROM openjdk:11-jre
COPY target/demo.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
