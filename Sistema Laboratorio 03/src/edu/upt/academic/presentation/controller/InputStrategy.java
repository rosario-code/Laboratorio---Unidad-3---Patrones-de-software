package edu.upt.academic.presentation.controller;

public interface InputStrategy {
    void registrarMatricula(String codigoEstudiante, String codigoCurso);
    void anularMatricula(String codigoEstudiante, String codigoCurso);
}
