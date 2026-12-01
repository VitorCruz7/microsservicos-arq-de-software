package br.ucsal.monitoria.curso.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.EnumSet;
import java.util.Set;

@Entity
@Table(name = "cursos")
@Getter
@Setter
public class Curso extends EntidadeComStatus {

    @Column(nullable = false, length = 20)
    private String sigla;

    @Column(nullable = false, length = 200)
    private String descricao;

    @Column(name = "centro_academico_id", nullable = false)
    private Long centroAcademicoId;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "curso_turnos", joinColumns = @JoinColumn(name = "curso_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "turno", nullable = false, length = 15)
    private Set<Turno> turnos = EnumSet.noneOf(Turno.class);

    @Column(name = "coordenador_nome", nullable = false, length = 150)
    private String coordenadorNome;
}
