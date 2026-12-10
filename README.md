# MedPro API

API REST de uma clínica médica (Spring Boot 4 + Java 25 + PostgreSQL + Flyway + JWT).

## Como rodar

1. Instale o Docker Desktop.
2. Na pasta do projeto: `docker compose up -d --build`
3. A API fica em `http://localhost:8080` (banco PostgreSQL na porta 5440).

## Usuário de teste (gravado na migration V6)

`POST /login` com `{"login": "andre.roberto@medpro.com", "senha": "123456"}` devolve o token.
Envie-o nas demais rotas no cabeçalho `Authorization: Bearer <token>`.

## Rotas

| Verbo | Rota | Retorno |
|---|---|---|
| POST | /login | 200 + token (única rota pública) |
| POST | /medicos, /pacientes | 201 + Location |
| GET | /medicos, /pacientes | 200, paginado (`?size=&page=&sort=`) |
| GET | /medicos/{id}, /pacientes/{id} | 200 ou 404 |
| PUT | /medicos, /pacientes | 200 |
| DELETE | /medicos/{id}, /pacientes/{id} | 204 (exclusão lógica) |

Variáveis de ambiente: `DB_URL`, `DB_USER`, `DB_PASSWORD`, `JWT_SECRET`, `PORT`.
