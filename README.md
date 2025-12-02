# Biblio Backend (generated from Flutter models)

This Spring Boot project implements two main entities based on your Flutter models:
- Livro (codigo:int, nome:String, quantidade:int)
- Emprestimo (id:int, cliente:String, livro:String)

It includes:
- JPA entities that mirror the Flutter models
- Repositories, Services, Controllers (REST)
- DTOs and simple Mapper
- JWT security (register/login endpoints are public)
- MySQL configuration (application.yml)

## How to run
1. Create database:
   `CREATE DATABASE biblio;`
2. Adjust `src/main/resources/application.yml` with your MySQL user/password.
3. Build & run:
   `mvn clean package`
   `mvn spring-boot:run`
4. Test endpoints (Postman/Insomnia):
   - POST /api/auth/register  -> { "email":"x", "senha":"y" }
   - POST /api/auth/login     -> { "email":"x", "senha":"y" }
   - GET /api/livros
   - POST /api/livros
   - GET /api/emprestimos
   - POST /api/emprestimos

