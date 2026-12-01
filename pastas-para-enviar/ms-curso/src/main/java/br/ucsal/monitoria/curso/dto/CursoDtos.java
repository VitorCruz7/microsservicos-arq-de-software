package br.ucsal.monitoria.curso.dto;

import br.ucsal.monitoria.curso.model.Status;
import br.ucsal.monitoria.curso.model.Turno;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

public final class CursoDtos {

    private CursoDtos() {
    }

    public record CursoRequest(
            @NotBlank(message = "Informe a sigla") @Size(max = 20) String sigla,
            @NotBlank(message = "Informe a descrição") @Size(max = 200) String descricao,
            @NotNull(message = "Informe o Centro Acadêmico") Long centroAcademicoId,
            @NotEmpty(message = "Informe ao menos um turno") Set<Turno> turnos,
            @NotBlank(message = "Informe o(a) coordenador(a) do curso") @Size(max = 150) String coordenadorNome) {
    }

    public record CursoResponse(Long id, String sigla, String descricao, Long centroAcademicoId,
                                List<Turno> turnos, String coordenadorNome, Status status,
                                LocalDateTime dataCadastro) {
    }
}
