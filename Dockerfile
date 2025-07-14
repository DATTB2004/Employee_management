# -------- Stage 1: Build ----------
FROM maven:3.5.2-jdk-8-alpine AS MAVEN_BUILD
MAINTAINER Longnd
COPY pom.xml /build/
COPY src /build/src/
WORKDIR /build/
RUN mvn clean install

# -------- Stage 2: Run ----------
FROM openjdk:8-jre-alpine
WORKDIR /app
COPY --from=MAVEN_BUILD /build/target/my_project-1.0.0.jar /app/
EXPOSE 8084
ENTRYPOINT ["java", "-jar", "my_project-1.0.0.jar"]