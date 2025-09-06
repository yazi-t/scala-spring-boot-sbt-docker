FROM sbtscala/scala-sbt:eclipse-temurin-24.0.1_9_1.10.11_3.7.0 AS builder
LABEL authors="Yazi"

WORKDIR /app

# Copy build config separately to cache dependencies
COPY build.sbt .
COPY project/ ./project/

# Pre-download dependencies and plugins
#RUN sbt update

# Now copy the source code
COPY . .

# Build fat JAR
RUN sbt assembly

FROM openjdk:22-jdk

WORKDIR /app

COPY --from=builder /app/target/scala-*/scala-crud-app.jar /app/app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
CMD ["--spring.profiles.active=dev"]

