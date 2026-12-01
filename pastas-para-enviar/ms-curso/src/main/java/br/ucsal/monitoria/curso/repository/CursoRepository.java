package br.ucsal.monitoria.curso.repository;

import br.ucsal.monitoria.curso.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CursoRepository extends JpaRepository<Curso, Long> {

    List<Curso> findAllByOrderBySiglaAsc();

    List<Curso> findByCentroAcademicoIdOrderBySiglaAsc(Long centroAcademicoId);

    boolean existsByCentroAcademicoId(Long centroAcademicoId);

    boolean existsByCentroAcademicoIdAndSiglaIgnoreCase(Long centroAcademicoId, String sigla);

    boolean existsByCentroAcademicoIdAndSiglaIgnoreCaseAndIdNot(Long centroAcademicoId, String sigla, Long id);
}
