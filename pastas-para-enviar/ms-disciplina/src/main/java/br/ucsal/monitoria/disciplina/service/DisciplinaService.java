package br.ucsal.monitoria.disciplina.service;

import br.ucsal.monitoria.disciplina.config.Solicitante;
import br.ucsal.monitoria.disciplina.dto.DisciplinaDtos.DisciplinaRequest;
import br.ucsal.monitoria.disciplina.dto.DisciplinaDtos.DisciplinaResponse;
import br.ucsal.monitoria.disciplina.dto.StatusRequest;
import br.ucsal.monitoria.disciplina.exception.BusinessException;
import br.ucsal.monitoria.disciplina.exception.ResourceNotFoundException;
import br.ucsal.monitoria.disciplina.model.Disciplina;
import br.ucsal.monitoria.disciplina.repository.DisciplinaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class DisciplinaService {

    private final DisciplinaRepository repository;

    public DisciplinaService(DisciplinaRepository repository) {
        this.repository = repository;
    }

    public List<DisciplinaResponse> listar(Solicitante logado) {
        List<Disciplina> lista = logado.isAdmin()
                ? repository.findAllByOrderBySiglaAsc()
                : repository.findByDocenteIdOrderBySiglaAsc(logado.docenteId());
        return lista.stream().map(DisciplinaService::toResponse).toList();
    }

    public DisciplinaResponse buscar(Long id, Solicitante logado) {
        return toResponse(getAutorizada(id, logado));
    }

    public DisciplinaResponse buscarInterno(Long id) {
        return toResponse(getEntity(id));
    }

    public boolean existe(Long cursoId, Long docenteId) {
        if (cursoId != null) {
            return repository.existsByCursoId(cursoId);
        }
        return docenteId != null && repository.existsByDocenteId(docenteId);
    }

    public List<DisciplinaResponse> listarTodas() {
        return repository.findAllByOrderBySiglaAsc().stream().map(DisciplinaService::toResponse).toList();
    }

    @Transactional
    public DisciplinaResponse criar(DisciplinaRequest req, Solicitante logado) {
        Disciplina d = new Disciplina();
        d.setDocenteId(docenteResponsavel(req, logado));
        aplicar(d, req);
        return toResponse(repository.save(d));
    }

    @Transactional
    public DisciplinaResponse atualizar(Long id, DisciplinaRequest req, Solicitante logado) {
        Disciplina d = getAutorizada(id, logado);
        if (logado.isAdmin() && req.docenteId() != null) {
            d.setDocenteId(req.docenteId());
        }
        aplicar(d, req);
        return toResponse(d);
    }

    @Transactional
    public DisciplinaResponse alterarStatus(Long id, StatusRequest req, Solicitante logado) {
        Disciplina d = getAutorizada(id, logado);
        d.alterarStatus(req.status());
        return toResponse(d);
    }

    @Transactional
    public void excluir(Long id, Solicitante logado) {
        repository.delete(getAutorizada(id, logado));
    }

    private Disciplina getEntity(Long id) {
        return repository.findById(id).orElseThrow(() -> ResourceNotFoundException.of("Disciplina", id));
    }

    private Disciplina getAutorizada(Long id, Solicitante logado) {
        Disciplina d = getEntity(id);
        if (!logado.isAdmin() && !d.getDocenteId().equals(logado.docenteId())) {
            throw BusinessException.forbidden("A disciplina pertence a outro docente.");
        }
        return d;
    }

    private static Long docenteResponsavel(DisciplinaRequest req, Solicitante logado) {
        Long docenteId = logado.isAdmin() && req.docenteId() != null ? req.docenteId() : logado.docenteId();
        if (docenteId == null) {
            throw BusinessException.badRequest("Informe o docente que leciona a disciplina.");
        }
        return docenteId;
    }

    private void aplicar(Disciplina d, DisciplinaRequest req) {
        String sigla = req.sigla().trim().toUpperCase();
        boolean duplicada = d.getId() == null
                ? repository.existsByCursoIdAndSiglaIgnoreCase(req.cursoId(), sigla)
                : repository.existsByCursoIdAndSiglaIgnoreCaseAndIdNot(req.cursoId(), sigla, d.getId());
        if (duplicada) {
            throw new BusinessException("O curso já possui uma disciplina com a sigla '%s'.".formatted(sigla));
        }
        d.setCursoId(req.cursoId());
        d.setSigla(sigla);
        d.setDescricao(req.descricao().trim());
        d.setCargaHoraria(req.cargaHoraria());
    }

    private static DisciplinaResponse toResponse(Disciplina d) {
        return new DisciplinaResponse(d.getId(), d.getSigla(), d.getDescricao(), d.getCursoId(), d.getCargaHoraria(),
                d.getDocenteId(), d.getStatus(), d.getDataCadastro());
    }
}
