package edu.upt.academic.domain;

public class Matricula {
    private final String codigoEstudiante;
    private final String codigoCurso;
    private EstadoAcademico estado;

    public Matricula(String codigoEstudiante, String codigoCurso) {
        this.codigoEstudiante = codigoEstudiante;
        this.codigoCurso = codigoCurso;
        this.estado = EstadoAcademico.ACTIVA;
    }

    public void anular() {
        if (estado == EstadoAcademico.ANULADA) {
            throw new ReglaAcademicaException("La matrícula ya se encuentra anulada.");
        }
        estado = EstadoAcademico.ANULADA;
    }

    public boolean estaActiva() {
        return estado == EstadoAcademico.ACTIVA;
    }

    public boolean perteneceA(String codigoEstudiante) {
        return this.codigoEstudiante.equals(codigoEstudiante);
    }

    public String getCodigoCurso() {
        return codigoCurso;
    }

    public EstadoAcademico getEstado() {
        return estado;
    }
}
