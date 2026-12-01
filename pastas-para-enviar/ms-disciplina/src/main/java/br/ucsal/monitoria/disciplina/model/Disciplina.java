package br.ucsal.monitoria.disciplina.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "disciplinas")
@Getter
@Setter
public class Disciplina extends EntidadeComStatus {

    @Column(nullable = false, length = 20)
    private String sigla;

    @Column(nullable = false, length = 200)
    private String descricao;

    @Column(name = "curso_id", nullable = false)
    private Long cursoId;

    @Column(name = "carga_horaria", nullable = false)
    private int cargaHoraria;

    @Column(name = "docente_id", nullable = false)
    private Long docenteId;
}
