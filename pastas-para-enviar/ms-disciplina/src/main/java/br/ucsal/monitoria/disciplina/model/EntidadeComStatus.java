package br.ucsal.monitoria.disciplina.model;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@MappedSuperclass
@Getter
@Setter
public abstract class EntidadeComStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Status status = Status.ATIVO;

    @Column(name = "data_cadastro", nullable = false, updatable = false)
    private LocalDateTime dataCadastro = LocalDateTime.now();

    public boolean isAtivo() {
        return status == Status.ATIVO;
    }

    public void alterarStatus(Status novo) {
        if (status == novo) {
            throw new br.ucsal.monitoria.disciplina.exception.BusinessException(novo == Status.ATIVO
                    ? "O cadastro já está ativo." : "O cadastro já está inativo.");
        }
        status = novo;
    }
}
