# MyPass

Exercício de Java Advanced.

Backend criado no Spring Initializr com Java 17.

Dependências usadas:
- Spring Web
- Spring Security
- OAuth2 Resource Server
- Spring Data JPA
- H2

Usuários:
- joao / 123456
- maria / 123456

Rotas:
- POST /login
- GET /pass

Para rodar o backend:

```bash
cd backend
mvn spring-boot:run
```

Para rodar o frontend:

```bash
cd frontend
npm install
npm run dev
```
