# CineAPI

API REST para gestão de filmes, diretores e avaliações, com autenticação via Spring Security, persistência em PostgreSQL e documentação OpenAPI. Projeto de estudo desenvolvido durante o curso técnico.

## Stack

Java · Spring Boot 3.5 · Spring Data JPA · Spring Security · PostgreSQL · Bean Validation · Springdoc OpenAPI · Maven

## Como rodar

1. Crie o banco `CineAPI` em um PostgreSQL local na porta `5432`.
2. Ajuste usuário e senha em `src/main/resources/application.properties`.
3. Execute:

```bash
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8080` e o Swagger em `http://localhost:8080/swagger-ui.html`.

## Status

Projeto de curso, arquivado para consulta.
