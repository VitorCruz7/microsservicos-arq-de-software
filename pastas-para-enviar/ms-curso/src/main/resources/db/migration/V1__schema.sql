CREATE TABLE cursos (
    id                   BIGSERIAL PRIMARY KEY,
    sigla                VARCHAR(20)  NOT NULL,
    descricao            VARCHAR(200) NOT NULL,
    centro_academico_id  BIGINT       NOT NULL, -- id do CA no ms-centro-academico
    coordenador_nome     VARCHAR(150) NOT NULL,
    status               VARCHAR(10)  NOT NULL DEFAULT 'ATIVO',
    data_cadastro        TIMESTAMP    NOT NULL DEFAULT NOW(),
    CONSTRAINT uk_curso_sigla UNIQUE (centro_academico_id, sigla)
);

CREATE TABLE curso_turnos (
    curso_id BIGINT      NOT NULL REFERENCES cursos (id) ON DELETE CASCADE,
    turno    VARCHAR(15) NOT NULL,
    PRIMARY KEY (curso_id, turno)
);
CREATE INDEX idx_cursos_ca ON cursos (centro_academico_id);
