FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY  target/ecom-app.jar .
ENTRYPOINT [ "java" , "-jar","ecom-app.jar" ]