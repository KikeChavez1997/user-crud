# CRUD simple de usuarios (Spring Boot 3 + H2 en memoria)

## Cómo correr
```bash
mvn spring-boot:run
# o
mvn clean package && java -jar target/sb3-h2-user-crud-simple-0.1.0.jar
```

- Swagger UI: http://localhost:8080/swagger-ui.html
- H2 Console: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:userdb`
  - user: `sa`
  - pass: `password`

## Endpoints
- GET    /api/users
- GET    /api/users/{id}
- POST   /api/users
- PUT    /api/users/{id}
- DELETE /api/users/{id}
