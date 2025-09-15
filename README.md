# Loja Online – API REST

## Requisitos
- Java 17
- Maven 3.8+
- Spring Boot 3.3.x
- H2 Database (memória)

## Como executar
```bash
mvn spring-boot:run
```
- Swagger: http://localhost:8080/swagger-ui.html
- H2 Console: http://localhost:8080/h2-console
  - JDBC URL: jdbc:h2:mem:loja_db
  - User: sa
  - Password: (vazio)

## Endpoints
### Clientes
- GET /clientes?nome=&email=&page=&size=
- GET /clientes/{id}
- POST /clientes
- PUT /clientes/{id}
- DELETE /clientes/{id}

### Produtos
- GET /produtos?categoria=&ativo=&page=&size=
- GET /produtos/{id}
- POST /produtos
- PUT /produtos/{id}
- DELETE /produtos/{id}

## Exemplos (cURL)
```bash
curl -X POST http://localhost:8080/clientes -H "Content-Type: application/json" -d "{"nome":"Ana","email":"ana@email.com","documento":"123"}"
curl "http://localhost:8080/clientes?page=0&size=10"
curl -X POST http://localhost:8080/produtos -H "Content-Type: application/json" -d "{"nome":"Mouse","preco":120.0,"categoria":"Acessorios","descricao":"USB"}"
```

## Estrutura
```
src/main/java/br/com/loja
  config/
  controller/
  domain/
  dto/
  exception/
  repository/
  service/
src/main/resources
  application.yml
  data.sql
```
## Identificação
- Vinicius Souza e Silva – RM 552781
