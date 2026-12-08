package edu.upt.academic.presentation.view;
import java.util.ArrayList;
import java.util.List;

// composite para que la notifiacion llegue por igual a las vistas simples y a las compuestas
public class CompositeAcademicView implements AcademicView {
    private final String titulo;
    // conjunto de listas hijas
    private final List<AcademicView> children = new ArrayList<>();

    public CompositeAcademicView(String titulo) {
        this.titulo = titulo;
    }

    public void addView(AcademicView view) {
        children.add(view);
    }

    @Override
    public void onModelUpdated(String courseCode, int enrolledCount, int maxCapacity) {
        for (AcademicView child : children) {
            child.onModelUpdated(courseCode, enrolledCount, maxCapacity);
        } //render ya no se llama aqui, se llama en 
    }

    @Override
    public void render() {
        System.out.println("=== " + titulo + " ===");
        for (AcademicView child : children) {
            child.render();
        }
        System.out.println();
    }
}
