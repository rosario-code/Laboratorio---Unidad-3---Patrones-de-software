package edu.upt.academic.application;
import edu.upt.academic.domain.Curso;

public record EstadisticaCurso(String codigo, String nombre, int inscritos, int cupoMaximo) {
    public static EstadisticaCurso desde(Curso curso) {
        return new EstadisticaCurso(curso.getCodigo(), curso.getNombre(), curso.getInscritos(), curso.getCupoMaximo());
    }
}
