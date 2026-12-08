package edu.upt.academic.presentation.controller;
import java.util.HashMap;
import java.util.Map;

public record Solicitud(String ruta, Map<String, String> parametros) {
    public static Solicitud desde(String peticion) {
        if (peticion == null || peticion.isBlank()) {
            throw new SolicitudInvalidaException("La peticion esta vacia.");
        }
        String[] partes = peticion.trim().split("\\?", 2);
        return new Solicitud(partes[0], leerParametros(partes.length > 1 ? partes[1] : ""));
    }

    private static Map<String, String> leerParametros(String consulta) {
        Map<String, String> parametros = new HashMap<>();
        for (String par : consulta.split("&")) {
            String[] claveValor = par.split("=", 2);
            if (claveValor.length == 2) {
                parametros.put(claveValor[0], claveValor[1]);
            }
        }
        return parametros;
    }

    public String parametro(String nombre) {
        String valor = parametros.get(nombre);
        if (valor == null || valor.isBlank()) {
            throw new SolicitudInvalidaException("Falta el parametro obligatorio '" + nombre + "' en " + ruta + ".");
        }
        return valor;
    }
}
