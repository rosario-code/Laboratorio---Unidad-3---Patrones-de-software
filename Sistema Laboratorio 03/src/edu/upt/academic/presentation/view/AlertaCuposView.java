package edu.upt.academic.presentation.view;
import java.util.LinkedHashMap;
import java.util.Map;

public class AlertaCuposView implements AcademicView {
    private static final int UMBRAL_VACANTES = 2;
    private final Map<String, Integer> vacantesPorCurso = new LinkedHashMap<>();

    @Override
    public void onModelUpdated(String courseCode, int enrolledCount, int maxCapacity) {
        vacantesPorCurso.put(courseCode, maxCapacity - enrolledCount);
    }

    @Override
    public void render() {
        vacantesPorCurso.forEach(this::mostrarAlerta);
    }

    private void mostrarAlerta(String codigo, int vacantes) {
        if (vacantes == 0) {
            System.out.println("  [ALERTA] " + codigo + ": sin vacantes disponibles.");
        } else if (vacantes <= UMBRAL_VACANTES) {
            System.out.println("  [AVISO]  " + codigo + ": quedan " + vacantes + " vacante(s).");
        }
    }
}
