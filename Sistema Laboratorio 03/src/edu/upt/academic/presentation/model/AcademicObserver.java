package edu.upt.academic.presentation.model;

// contrato para la clase observada
public interface AcademicObserver {
    void onModelUpdated(String courseCode, int enrolledCount, int maxCapacity);
}
