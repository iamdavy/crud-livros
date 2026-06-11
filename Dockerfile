FROM maven:3.9.6-eclipse-temurin-17 AS build
COPY . /app
WORKDIR /app
RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/crud-livros-1.0-SNAPSHOT.jar app.jar

RUN mkdir ./data
ENTRYPOINT ["java", "-jar", "app.jar"]
