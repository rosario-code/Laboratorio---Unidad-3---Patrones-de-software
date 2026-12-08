package edu.upt.academic.application;
import edu.upt.academic.domain.Curso;
import edu.upt.academic.domain.CursoRepository;
import edu.upt.academic.domain.ReglaAcademicaException;

public class AnularMatriculaUseCase {
    private final CursoRepository cursoRepository;

    public AnularMatriculaUseCase(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    public EstadisticaCurso ejecutar(String codigoEstudiante, String codigoCurso) {
        Curso curso = cursoRepository.buscarPorCodigo(codigoCurso)
                .orElseThrow(() -> new ReglaAcademicaException("El curso " + codigoCurso + " no existe."));
        curso.anularMatricula(codigoEstudiante);
        cursoRepository.guardar(curso);
        return EstadisticaCurso.desde(curso);
    }
}
