package edu.upt.academic.presentation.model;

// contrato para la clase que observa    
public interface AcademicSubject {
    void attach(AcademicObserver observer);
    void detach(AcademicObserver observer);
}
