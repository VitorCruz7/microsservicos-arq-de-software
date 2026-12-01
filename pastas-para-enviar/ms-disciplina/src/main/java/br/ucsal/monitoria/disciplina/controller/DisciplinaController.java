package br.ucsal.monitoria.disciplina.controller;

import br.ucsal.monitoria.disciplina.config.Solicitante;
import br.ucsal.monitoria.disciplina.dto.DisciplinaDtos.DisciplinaRequest;
import br.ucsal.monitoria.disciplina.dto.DisciplinaDtos.DisciplinaResponse;
import br.ucsal.monitoria.disciplina.dto.StatusRequest;
import br.ucsal.monitoria.disciplina.service.DisciplinaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/disciplinas")
public class DisciplinaController {

    private final DisciplinaService service;

    public DisciplinaController(DisciplinaService service) {
        this.service = service;
    }

    @GetMapping
    public List<DisciplinaResponse> listar() {
        return service.listar(Solicitante.atual());
    }

    @GetMapping("/todas")
    public List<DisciplinaResponse> listarTodas() {
        return service.listarTodas();
    }

    @GetMapping("/existe")
    public boolean existe(@RequestParam(required = false) Long cursoId, @RequestParam(required = false) Long docenteId) {
        return service.existe(cursoId, docenteId);
    }

    @GetMapping("/{id}")
    public DisciplinaResponse buscar(@PathVariable Long id) {
        return service.buscar(id, Solicitante.atual());
    }

    @GetMapping("/{id}/interno")
    public DisciplinaResponse buscarInterno(@PathVariable Long id) {
        return service.buscarInterno(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DisciplinaResponse criar(@Valid @RequestBody DisciplinaRequest req) {
        return service.criar(req, Solicitante.atual());
    }

    @PutMapping("/{id}")
    public DisciplinaResponse atualizar(@PathVariable Long id, @Valid @RequestBody DisciplinaRequest req) {
        return service.atualizar(id, req, Solicitante.atual());
    }

    @PatchMapping("/{id}/status")
    public DisciplinaResponse alterarStatus(@PathVariable Long id, @Valid @RequestBody StatusRequest req) {
        return service.alterarStatus(id, req, Solicitante.atual());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        service.excluir(id, Solicitante.atual());
    }
}
