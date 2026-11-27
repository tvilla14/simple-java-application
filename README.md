# Message Board

A minimal message board built with Java 21, Spring Boot, Thymeleaf, Spring Data
JPA, and an in-memory H2 database.

## Run locally

```sh
mvn spring-boot:run
```

Open <http://localhost:8080> to add and delete messages. Messages are stored in
an in-memory database and reset when the application stops.

## Verify and package

```sh
mvn compile
mvn checkstyle:check
mvn spotbugs:check
mvn test
mvn package
mvn javadoc:javadoc
```

The GitLab CI pipeline runs these checks and publishes the packaged JAR as a job
artifact. Build the Docker image after packaging with `docker build -t message-board .`.
