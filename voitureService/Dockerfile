FROM maven:3.9.6-eclipse-temurin-21 AS builder
WORKDIR /app
COPY ./src ./src
COPY ./pom.xml .
RUN mvn -q -DskipTests clean package

FROM eclipse-temurin:21-jre-alpine
VOLUME /tmp
ARG JAR_FILE=target/*.jar
COPY --from=builder /app/${JAR_FILE} voiture-service.jar
ENTRYPOINT ["java","-jar","/voiture-service.jar"]
