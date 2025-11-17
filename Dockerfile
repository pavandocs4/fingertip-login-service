FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY target/*.jar login-service.jar
ENTRYPOINT [ "java", "-jar", "login-service.jar" ]