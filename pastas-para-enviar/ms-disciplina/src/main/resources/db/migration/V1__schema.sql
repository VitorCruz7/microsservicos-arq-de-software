CREATE TABLE disciplinas (
    id            BIGSERIAL PRIMARY KEY,
    sigla         VARCHAR(20)  NOT NULL,
    descricao     VARCHAR(200) NOT NULL,
    curso_id      BIGINT       NOT NULL, -- ms-curso
    carga_horaria INTEGER      NOT NULL CHECK (carga_horaria > 0),
    docente_id    BIGINT       NOT NULL, -- ms-docente
    status        VARCHAR(10)  NOT NULL DEFAULT 'ATIVO',
    data_cadastro TIMESTAMP    NOT NULL DEFAULT NOW(),
    CONSTRAINT uk_disciplina_sigla UNIQUE (curso_id, sigla)
);
CREATE INDEX idx_disciplinas_curso ON disciplinas (curso_id);
CREATE INDEX idx_disciplinas_docente ON disciplinas (docente_id);
