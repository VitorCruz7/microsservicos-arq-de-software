-- centro_academico_id: 1 = CCET (UCSAL), 3 = CTC (PUC-Rio)
INSERT INTO cursos (id, sigla, descricao, centro_academico_id, coordenador_nome) VALUES
    (1, 'BES', 'Bacharelado em Engenharia de Software', 1, 'Coordenador(a) de Eng. de Software'),
    (2, 'ADS', 'Tecnológico em Análise e Desenvolvimento de Sistemas', 1, 'Coordenador(a) de ADS'),
    (3, 'CC', 'Ciência da Computação', 3, 'Coordenador(a) de Ciência da Computação');
SELECT setval('cursos_id_seq', (SELECT MAX(id) FROM cursos));

INSERT INTO curso_turnos (curso_id, turno) VALUES
    (1, 'NOTURNO'), (1, 'MATUTINO'), (2, 'NOTURNO'), (3, 'MATUTINO'), (3, 'VESPERTINO');
