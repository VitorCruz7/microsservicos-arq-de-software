# ms-disciplina — Disciplinas

Microserviço do **Sistema de Controle de Monitoria de Alunos** (TED 2ª unidade — arquitetura de microserviços
com composição por **orquestração**).

Responsável pelas **disciplinas** que o docente leciona (sigla, descrição, curso, carga horária, docente). O colaborador só vê/altera as próprias (headers `X-User-*`/`X-Docente-Id` repassados pela API Gateway). Banco próprio: `disciplina_db`.

## Endpoints (internos — consumidos apenas pela API Gateway/orquestrador)

| Método | Caminho | Descrição |
|---|---|---|
| GET | /disciplinas | Lista (admin: todas; colaborador: as próprias) |
| GET | /disciplinas/todas | Todas (uso interno do orquestrador) |
| GET | /disciplinas/existe?cursoId=\|docenteId= | Há disciplinas vinculadas? |
| GET | /disciplinas/{id} e /{id}/interno | Busca (com / sem regra de posse) |
| POST / PUT | /disciplinas[/{id}] | Cadastra / atualiza (sigla única por curso) |
| PATCH | /disciplinas/{id}/status | Inativa/reativa |
| DELETE | /disciplinas/{id} | Exclui |

## Estrutura

```
src/main/java/br/ucsal/monitoria/...
 ├─ controller/   endpoints REST
 ├─ dto/          objetos de entrada e saída (records)
 ├─ model/        entidades JPA (dados próprios do microserviço)
 ├─ repository/   Spring Data JPA
 ├─ service/      regras de negócio do próprio domínio
 ├─ config/       filtro X-Gateway-Key e configurações
 └─ exception/    erros padronizados (JSON com "message")
```

## Executar

- Com Docker (recomendado): pelo `docker-compose.yml` da pasta raiz do projeto.
- Local: `mvn spring-boot:run` (requer o Eureka em `http://localhost:8761` e, se houver banco, o PostgreSQL).

Registra-se no **Service Discovery (Eureka)** com o nome `ms-disciplina`.
