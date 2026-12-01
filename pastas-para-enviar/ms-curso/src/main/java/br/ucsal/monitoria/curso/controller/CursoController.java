package br.ucsal.monitoria.curso.controller;

import br.ucsal.monitoria.curso.dto.CursoDtos.CursoRequest;
import br.ucsal.monitoria.curso.dto.CursoDtos.CursoResponse;
import br.ucsal.monitoria.curso.dto.StatusRequest;
import br.ucsal.monitoria.curso.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    private final CursoService service;

    public CursoController(CursoService service) {
        this.service = service;
    }

    @GetMapping
    public List<CursoResponse> listar(@RequestParam(required = false) Long centroAcademicoId) {
        return service.listar(centroAcademicoId);
    }

    @GetMapping("/existe")
    public boolean existe(@RequestParam Long centroAcademicoId) {
        return service.existe(centroAcademicoId);
    }

    @GetMapping("/{id}")
    public CursoResponse buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CursoResponse criar(@Valid @RequestBody CursoRequest req) {
        return service.criar(req);
    }

    @PutMapping("/{id}")
    public CursoResponse atualizar(@PathVariable Long id, @Valid @RequestBody CursoRequest req) {
        return service.atualizar(id, req);
    }

    @PatchMapping("/{id}/status")
    public CursoResponse alterarStatus(@PathVariable Long id, @Valid @RequestBody StatusRequest req) {
        return service.alterarStatus(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}
