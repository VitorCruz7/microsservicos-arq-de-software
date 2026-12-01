# ms-curso — Cursos

Microserviço do **Sistema de Controle de Monitoria de Alunos** (TED 2ª unidade — arquitetura de microserviços
com composição por **orquestração**).

Responsável pelo cadastro dos **cursos** (sigla, descrição, turnos, coordenador), cada um vinculado a um Centro Acadêmico (`centroAcademicoId`). Banco próprio: `curso_db`.

## Endpoints (internos — consumidos apenas pela API Gateway/orquestrador)

| Método | Caminho | Descrição |
|---|---|---|
| GET | /cursos?centroAcademicoId= | Lista |
| GET | /cursos/existe?centroAcademicoId= | O CA possui cursos? |
| GET | /cursos/{id} | Busca |
| POST / PUT | /cursos[/{id}] | Cadastra / atualiza (sigla única por CA) |
| PATCH | /cursos/{id}/status | Inativa/reativa |
| DELETE | /cursos/{id} | Exclui |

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

Registra-se no **Service Discovery (Eureka)** com o nome `ms-curso`.
