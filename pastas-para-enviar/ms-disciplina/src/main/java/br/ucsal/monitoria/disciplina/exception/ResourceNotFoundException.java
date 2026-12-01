package br.ucsal.monitoria.disciplina.exception;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public static ResourceNotFoundException of(String recurso, Object id) {
        return new ResourceNotFoundException("%s não encontrado(a) (id=%s).".formatted(recurso, id));
    }
}
