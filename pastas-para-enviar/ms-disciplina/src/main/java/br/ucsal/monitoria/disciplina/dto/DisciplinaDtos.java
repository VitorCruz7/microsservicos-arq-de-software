package br.ucsal.monitoria.disciplina.dto;

import br.ucsal.monitoria.disciplina.model.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public final class DisciplinaDtos {

    private DisciplinaDtos() {
    }

    /** "docenteId" só vale para o ADMIN; para o colaborador é o próprio docente. */
    public record DisciplinaRequest(
            @NotBlank(message = "Informe a sigla") @Size(max = 20) String sigla,
            @NotBlank(message = "Informe a descrição") @Size(max = 200) String descricao,
            @NotNull(message = "Informe o curso") Long cursoId,
            @NotNull(message = "Informe a carga horária") @Positive(message = "A carga horária deve ser positiva")
            Integer cargaHoraria,
            Long docenteId) {
    }

    public record DisciplinaResponse(Long id, String sigla, String descricao, Long cursoId, int cargaHoraria,
                                     Long docenteId, Status status, LocalDateTime dataCadastro) {
    }
}
