package edu.upt.academic;
import edu.upt.academic.application.AnularMatriculaUseCase;
import edu.upt.academic.application.ConsultarEstadisticasUseCase;
import edu.upt.academic.application.RegistrarMatriculaUseCase;
import edu.upt.academic.domain.Curso;
import edu.upt.academic.domain.CursoRepository;
import edu.upt.academic.infrastructure.InMemoryCursoRepository;
import edu.upt.academic.presentation.controller.AcademicFrontController;
import edu.upt.academic.presentation.controller.StandardInputStrategy;
import edu.upt.academic.presentation.model.MatriculaModel;
import edu.upt.academic.presentation.view.AlertaCuposView;
import edu.upt.academic.presentation.view.CompositeAcademicView;
import edu.upt.academic.presentation.view.ResumenTablaView;

public class Main {
    public static void main(String[] args) {
        CursoRepository cursoRepository = new InMemoryCursoRepository();
        cursoRepository.guardar(new Curso("SI-889", "Patrones de Software", 3));
        cursoRepository.guardar(new Curso("SI-885", "Calidad de Software", 30));

        MatriculaModel model = new MatriculaModel();
        CompositeAcademicView panel = new CompositeAcademicView("Panel Académico Actualizado");
        panel.addView(new ResumenTablaView());
        panel.addView(new AlertaCuposView());
        model.attach(panel);

        StandardInputStrategy estrategiaEstandar = new StandardInputStrategy(
                new RegistrarMatriculaUseCase(cursoRepository),
                new AnularMatriculaUseCase(cursoRepository),
                model);
        AcademicFrontController frontController = new AcademicFrontController(
                estrategiaEstandar,
                new ConsultarEstadisticasUseCase(cursoRepository),
                model,
                panel);

        String[] solicitudes = {
                "curso/listar",
                "matricula/registrar?estudiante=2023001&curso=SI-889",
                "matricula/registrar?estudiante=2023002&curso=SI-889",
                "matricula/registrar?estudiante=2023003&curso=SI-889",
                "matricula/registrar?estudiante=2023004&curso=SI-889",
                "matricula/registrar?estudiante=2023001&curso=SI-889",
                "matricula/anular?estudiante=2023002&curso=SI-889",
                "matricula/registrar?estudiante=2023005",
                "matricula/borrar?estudiante=2023001&curso=SI-889",
                "sistema/cerrar",
                "matricula/registrar?estudiante=2023006&curso=SI-885",
                "curso/listar"
        };
        for (String solicitud : solicitudes) {
            frontController.procesar(solicitud);
        }
    }
}
