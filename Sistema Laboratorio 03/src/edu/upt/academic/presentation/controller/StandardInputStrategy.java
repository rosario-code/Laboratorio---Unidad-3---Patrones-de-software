package edu.upt.academic.presentation.controller;
import edu.upt.academic.application.AnularMatriculaUseCase;
import edu.upt.academic.application.RegistrarMatriculaUseCase;
import edu.upt.academic.presentation.model.MatriculaModel;

// acepta registros y tambien anulaciones
public class StandardInputStrategy implements InputStrategy {

    private final RegistrarMatriculaUseCase registrarMatricula;
    private final AnularMatriculaUseCase anularMatricula;
    private final MatriculaModel model;

        //llama al caso de uso
    public StandardInputStrategy(RegistrarMatriculaUseCase registrarMatricula, AnularMatriculaUseCase anularMatricula, MatriculaModel model) {
        this.registrarMatricula = registrarMatricula;
        this.anularMatricula = anularMatricula;
        this.model = model; //entrega resultado al modelo
    }

    @Override
    public void registrarMatricula(String codigoEstudiante, String codigoCurso) {
        model.actualizarCurso(registrarMatricula.ejecutar(codigoEstudiante, codigoCurso));
    }

    @Override
    public void anularMatricula(String codigoEstudiante, String codigoCurso) {
        model.actualizarCurso(anularMatricula.ejecutar(codigoEstudiante, codigoCurso));
    }
}
