package edu.upt.academic.presentation.controller;

// esta solo permite la lectura y ante algunintento de modificacion lanza exception
public class ReadOnlyInputStrategy implements InputStrategy {

    @Override
    public void registrarMatricula(String codigoEstudiante, String codigoCurso) {
        throw new OperacionBloqueadaException("El periodo de matricula esta cerrado: no se permiten registros.");
    }           // lanza el exception de operacion bloqueada

    @Override
    public void anularMatricula(String codigoEstudiante, String codigoCurso) {
        throw new OperacionBloqueadaException("El periodo de matricula esta cerrado: no se permiten anulaciones.");
    }
}
