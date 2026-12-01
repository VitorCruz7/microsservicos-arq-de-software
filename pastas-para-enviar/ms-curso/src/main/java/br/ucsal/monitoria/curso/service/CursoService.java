package br.ucsal.monitoria.curso.service;

import br.ucsal.monitoria.curso.dto.CursoDtos.CursoRequest;
import br.ucsal.monitoria.curso.dto.CursoDtos.CursoResponse;
import br.ucsal.monitoria.curso.dto.StatusRequest;
import br.ucsal.monitoria.curso.exception.BusinessException;
import br.ucsal.monitoria.curso.exception.ResourceNotFoundException;
import br.ucsal.monitoria.curso.model.Curso;
import br.ucsal.monitoria.curso.repository.CursoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CursoService {

    private final CursoRepository repository;

    public CursoService(CursoRepository repository) {
        this.repository = repository;
    }

    public List<CursoResponse> listar(Long centroAcademicoId) {
        List<Curso> lista = centroAcademicoId == null
                ? repository.findAllByOrderBySiglaAsc()
                : repository.findByCentroAcademicoIdOrderBySiglaAsc(centroAcademicoId);
        return lista.stream().map(CursoService::toResponse).toList();
    }

    public CursoResponse buscar(Long id) {
        return toResponse(getEntity(id));
    }

    public boolean existe(Long centroAcademicoId) {
        return repository.existsByCentroAcademicoId(centroAcademicoId);
    }

    @Transactional
    public CursoResponse criar(CursoRequest req) {
        Curso curso = new Curso();
        aplicar(curso, req);
        return toResponse(repository.save(curso));
    }

    @Transactional
    public CursoResponse atualizar(Long id, CursoRequest req) {
        Curso curso = getEntity(id);
        aplicar(curso, req);
        return toResponse(curso);
    }

    @Transactional
    public CursoResponse alterarStatus(Long id, StatusRequest req) {
        Curso curso = getEntity(id);
        curso.alterarStatus(req.status());
        return toResponse(curso);
    }

    @Transactional
    public void excluir(Long id) {
        repository.delete(getEntity(id));
    }

    private Curso getEntity(Long id) {
        return repository.findById(id).orElseThrow(() -> ResourceNotFoundException.of("Curso", id));
    }

    private void aplicar(Curso curso, CursoRequest req) {
        String sigla = req.sigla().trim().toUpperCase();
        boolean duplicada = curso.getId() == null
                ? repository.existsByCentroAcademicoIdAndSiglaIgnoreCase(req.centroAcademicoId(), sigla)
                : repository.existsByCentroAcademicoIdAndSiglaIgnoreCaseAndIdNot(req.centroAcademicoId(), sigla, curso.getId());
        if (duplicada) {
            throw new BusinessException("O Centro Acadêmico já possui um curso com a sigla '%s'.".formatted(sigla));
        }
        curso.setCentroAcademicoId(req.centroAcademicoId());
        curso.setSigla(sigla);
        curso.setDescricao(req.descricao().trim());
        curso.setCoordenadorNome(req.coordenadorNome().trim());
        curso.getTurnos().clear();
        curso.getTurnos().addAll(req.turnos());
    }

    private static CursoResponse toResponse(Curso c) {
        return new CursoResponse(c.getId(), c.getSigla(), c.getDescricao(), c.getCentroAcademicoId(),
                c.getTurnos().stream().sorted().toList(), c.getCoordenadorNome(), c.getStatus(), c.getDataCadastro());
    }
}
