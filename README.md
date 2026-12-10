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
| POST | /consultas | 201 + Location |
| DELETE | /consultas | 204 (cancelamento) |
| GET | /consultas | 200, paginado e ordenado por data |
| GET | /consultas/{id} | 200 ou 404 |

## Consultas

Agendar: `{"idMedico": 1, "idPaciente": 2, "data": "15/12/2026 10:00"}`. O `idMedico` é opcional; sem ele, a API escolhe ao acaso um médico livre no horário.
Cancelar: `{"idConsulta": 1, "motivo": "PACIENTE_DESISTIU"}`. O motivo pode ser `PACIENTE_DESISTIU`, `MEDICO_CANCELOU` ou `OUTROS`.

Regras (cada uma numa classe em `service/consulta/validacoes`):
- a clínica atende de segunda a sábado, das 07:00 às 19:00;
- a consulta dura 1 hora;
- é preciso agendar com no mínimo 30 minutos de antecedência;
- não se agenda com paciente ou médico inativo;
- o paciente pode ter 1 consulta por dia;
- o médico não pode ter 2 consultas no mesmo horário;
- o cancelamento exige 24 horas de antecedência.

Quando uma regra é quebrada, a API responde `400 {"mensagem": "..."}`.

Variáveis de ambiente: `DB_URL`, `DB_USER`, `DB_PASSWORD`, `JWT_SECRET`, `PORT`.
