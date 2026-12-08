package edu.upt.academic.presentation.view;
import java.util.LinkedHashMap;
import java.util.Map;

public class ResumenTablaView implements AcademicView {
    private final Map<String, int[]> filas = new LinkedHashMap<>();

    @Override
    public void onModelUpdated(String courseCode, int enrolledCount, int maxCapacity) {
        filas.put(courseCode, new int[]{enrolledCount, maxCapacity});
    }

    @Override
    public void render() {
        System.out.println("  Curso     | Inscritos | Cupo");
        System.out.println("  ----------+-----------+-----");
        filas.forEach((codigo, valores) ->
                System.out.printf("  %-9s | %9d | %4d%n", codigo, valores[0], valores[1]));
    }
}
