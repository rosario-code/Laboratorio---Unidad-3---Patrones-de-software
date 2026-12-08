package edu.upt.academic.domain;
import java.util.ArrayList;
import java.util.List;

public class Curso {
    private final String codigo;
    private final String nombre;
    private final int cupoMaximo;
    private final List<Matricula> matriculas = new ArrayList<>();

    public Curso(String codigo, String nombre, int cupoMaximo) {
        if (cupoMaximo <= 0) {
            throw new ReglaAcademicaException("El cupo máximo debe ser mayor a cero.");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.cupoMaximo = cupoMaximo;
    }

    public void matricular(String codigoEstudiante) {
        if (tieneMatriculaActiva(codigoEstudiante)) {
            throw new ReglaAcademicaException("El estudiante " + codigoEstudiante + " ya está matriculado en " + codigo + ".");
        }
        if (getInscritos() >= cupoMaximo) {
            throw new ReglaAcademicaException("No existen vacantes disponibles en " + codigo + ".");
        }
        matriculas.add(new Matricula(codigoEstudiante, codigo));
    }

    public void anularMatricula(String codigoEstudiante) {
        matriculaActivaDe(codigoEstudiante).anular();
    }

    public int getInscritos() {
        return (int) matriculas.stream().filter(Matricula::estaActiva).count();
    }

    private boolean tieneMatriculaActiva(String codigoEstudiante) {
        return matriculas.stream().anyMatch(m -> m.estaActiva() && m.perteneceA(codigoEstudiante));
    }

    private Matricula matriculaActivaDe(String codigoEstudiante) {
        return matriculas.stream()
                .filter(m -> m.estaActiva() && m.perteneceA(codigoEstudiante))
                .findFirst()
                .orElseThrow(() -> new ReglaAcademicaException(
                        "El estudiante " + codigoEstudiante + " no tiene matrícula activa en " + codigo + "."));
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCupoMaximo() {
        return cupoMaximo;
    }
}
