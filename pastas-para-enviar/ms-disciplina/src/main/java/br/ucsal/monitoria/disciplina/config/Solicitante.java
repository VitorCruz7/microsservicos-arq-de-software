package br.ucsal.monitoria.disciplina.config;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/** Usuário logado, repassado pela API Gateway nos headers X-User-*. */
public record Solicitante(Long id, String username, String nome, List<String> roles,
                          Long docenteId, Long discenteId) {

    public static final String ADMIN = "ROLE_ADMIN";
    public static final String COLABORADOR = "ROLE_COLABORADOR";
    public static final String USUARIO = "ROLE_USUARIO";

    public static Solicitante atual() {
        HttpServletRequest req = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
                .getRequest();
        String roles = req.getHeader("X-User-Roles");
        return new Solicitante(longo(req.getHeader("X-User-Id")), texto(req.getHeader("X-User-Login")),
                texto(req.getHeader("X-User-Nome")),
                roles == null || roles.isBlank() ? List.of() : Arrays.stream(roles.split(",")).map(String::trim).toList(),
                longo(req.getHeader("X-Docente-Id")), longo(req.getHeader("X-Discente-Id")));
    }

    public boolean isAdmin() {
        return roles.contains(ADMIN);
    }

    private static Long longo(String v) {
        return v == null || v.isBlank() ? null : Long.valueOf(v.trim());
    }

    private static String texto(String v) {
        return v == null ? null : URLDecoder.decode(v, StandardCharsets.UTF_8);
    }
}
