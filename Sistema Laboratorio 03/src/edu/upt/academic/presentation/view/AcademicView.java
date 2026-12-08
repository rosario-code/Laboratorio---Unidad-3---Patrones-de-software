package edu.upt.academic.presentation.view;
import edu.upt.academic.presentation.model.AcademicObserver;

// extiende del contrato del observado
public interface AcademicView extends AcademicObserver {
    void render();
}
