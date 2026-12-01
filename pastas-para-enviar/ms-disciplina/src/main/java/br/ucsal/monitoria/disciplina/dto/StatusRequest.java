package br.ucsal.monitoria.disciplina.dto;

import br.ucsal.monitoria.disciplina.model.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record StatusRequest(
        @NotNull(message = "Informe o novo status") Status status,
        @NotBlank(message = "Informe o motivo (afastamento, desligamento, cancelamento...)")
        @Size(max = 500) String motivo) {
}
