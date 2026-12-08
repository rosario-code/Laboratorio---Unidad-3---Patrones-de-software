package edu.upt.academic.presentation.controller;

public class OperacionBloqueadaException extends RuntimeException {
    public OperacionBloqueadaException(String mensaje) {
        super(mensaje);
    }
}
