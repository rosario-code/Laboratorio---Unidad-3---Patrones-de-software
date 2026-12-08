package edu.upt.academic.presentation.controller;
import edu.upt.academic.application.ConsultarEstadisticasUseCase;
import edu.upt.academic.domain.ReglaAcademicaException;
import edu.upt.academic.presentation.model.MatriculaModel;
import edu.upt.academic.presentation.view.AcademicView;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public class AcademicFrontController {
    private final Map<String, Consumer<Solicitud>> rutas = new HashMap<>();
    private final ConsultarEstadisticasUseCase consultarEstadisticas;
    private final MatriculaModel model;
    private final AcademicView vistaPrincipal;
    private InputStrategy inputStrategy;

    public AcademicFrontController(InputStrategy inputStrategy, ConsultarEstadisticasUseCase consultarEstadisticas,MatriculaModel model,AcademicView vistaPrincipal) {
        this.inputStrategy = inputStrategy;   //define strategia
        this.consultarEstadisticas = consultarEstadisticas;
        this.model = model;
        this.vistaPrincipal = vistaPrincipal;
        registrarRutas();
    }

    private void registrarRutas() {
        rutas.put("matricula/registrar", this::registrarMatricula);
        rutas.put("matricula/anular", this::anularMatricula);
        rutas.put("curso/listar", this::listarCursos);
        rutas.put("sistema/cerrar", this::cerrarPeriodo);
    }

    public void procesar(String peticion) {
        mostrarPeticion(peticion);
        procesarControlandoErrores(peticion);
    }

    private void mostrarPeticion(String peticion) {
        System.out.println(">> " + peticion);
    }

    private void procesarControlandoErrores(String peticion) {
        try {
            despachar(peticion);
        } catch (SolicitudInvalidaException e) {
            reportarSolicitudInvalida(e);
        } catch (OperacionBloqueadaException e) {
            reportarOperacionBloqueada(e);
        } catch (ReglaAcademicaException e) {
            reportarReglaIncumplida(e);
        }
    }

    // esto permite que se cambie la estrategia en tiempo de ejecucion
    // por ejemplo, se puede cambia desde cerrarPerdiodo
    public void cambiarEstrategia(InputStrategy nuevaEstrategia) {
        this.inputStrategy = nuevaEstrategia;
    }

    private void despachar(String peticion) {
        Solicitud solicitud = Solicitud.desde(peticion);
        manejadorDe(solicitud.ruta()).accept(solicitud);
    }

    private Consumer<Solicitud> manejadorDe(String ruta) {
        Consumer<Solicitud> manejador = rutas.get(ruta);
        if (manejador == null) {
            throw new SolicitudInvalidaException("La ruta '" + ruta + "' no esta registrada.");
        }
        return manejador;
    }

    private void registrarMatricula(Solicitud solicitud) {
        inputStrategy.registrarMatricula(solicitud.parametro("estudiante"), solicitud.parametro("curso"));
        vistaPrincipal.render();
    }

    private void anularMatricula(Solicitud solicitud) {
        inputStrategy.anularMatricula(solicitud.parametro("estudiante"), solicitud.parametro("curso"));
        vistaPrincipal.render();
    }

    
    private void listarCursos(Solicitud solicitud) {
        model.cargarCursos(consultarEstadisticas.ejecutar());
        vistaPrincipal.render(); // aca se dibuja la pantalla con todos los cursos de una sola vez
    }

    private void cerrarPeriodo(Solicitud solicitud) {
        cambiarEstrategia(new ReadOnlyInputStrategy()); // aca se cierra el periodo y se cambia la estrategia
        System.out.println("   Periodo de matricula cerrado. El sistema pasa a modo solo lectura.\n");
    }

    private void reportarSolicitudInvalida(SolicitudInvalidaException e) {
        System.out.println("[Solicitud invalida]" + e.getMessage() + "\n");
    }

    private void reportarOperacionBloqueada(OperacionBloqueadaException e) {
        System.out.println("[Bloqueado]" + e.getMessage() + "\n");
    }

    private void reportarReglaIncumplida(ReglaAcademicaException e) {
        System.out.println("[Regla academica]" + e.getMessage() + "\n");
    }
}
