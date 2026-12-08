package edu.upt.academic.application;
import edu.upt.academic.domain.CursoRepository;
import java.util.List;

public class ConsultarEstadisticasUseCase {
    private final CursoRepository cursoRepository;

    public ConsultarEstadisticasUseCase(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    public List<EstadisticaCurso> ejecutar() {
        return cursoRepository.listar().stream()
                .map(EstadisticaCurso::desde)
                .toList();
    }
}
