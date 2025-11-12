# Spring Boot 3 + Java 17 Batch Processing Example

## Overview
This project demonstrates how to build a **Spring Boot 3** application using **Spring Batch** to read data from a CSV file, process it in chunks, and store the results in an **in-memory H2 database**.
It includes a job completion listener and a scheduler that triggers the job periodically.

## Run
1. Build: `mvn clean package`
2. Run: `java -jar target/spring-batch-employee-0.0.1-SNAPSHOT.jar`
3. H2 console: http://localhost:8080/h2-console  (JDBC URL: jdbc:h2:mem:batchdb)

## Project structure
See src/main/java for source files and src/main/resources for configuration and sample CSV.
