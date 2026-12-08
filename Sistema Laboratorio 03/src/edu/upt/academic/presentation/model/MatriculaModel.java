package edu.upt.academic.presentation.model;
import edu.upt.academic.application.EstadisticaCurso;
import java.util.ArrayList;
import java.util.List;

// observer para que la vista dibuje la pantalla segun lo q da el modelo
public class MatriculaModel implements AcademicSubject {

    // la lista de observadores
    private final List<AcademicObserver> observers = new ArrayList<>();

    @Override
    public void attach(AcademicObserver observer) {
        observers.add(observer);
    }

    @Override
    public void detach(AcademicObserver observer) {
        observers.remove(observer);
    }

    public void actualizarCurso(EstadisticaCurso curso) {
        notifyObservers(curso);
    }

    public void cargarCursos(List<EstadisticaCurso> cursos) {
        cursos.forEach(this::notifyObservers);
    }

    private void notifyObservers(EstadisticaCurso curso) {
        for (AcademicObserver observer : observers) {
            // notifica el estado actualizado del curso
            observer.onModelUpdated(curso.codigo(), curso.inscritos(), curso.cupoMaximo());
        }
    }
}
