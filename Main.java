import java.util.ArrayList;
import java.util.List;

// 1. Interfaz del Observador
interface ObservadorTarea {
    void actualizarEstado(String idTarea, String nombreTarea, String nuevoEstado);
}

// 2. Interfaz del Sujeto
interface SujetoTarea {
    void registrarObservador(ObservadorTarea o);
    void desvincularObservador(ObservadorTarea o);
    void notificarObservadores();
}

// 3. Sujeto Concreto
class Tarea implements SujetoTarea {
    private String idTarea;
    private String nombreTarea;
    private String estado;
    private List<ObservadorTarea> observadores;

    public Tarea(String idTarea, String nombreTarea, String estadoInicial) {
        this.idTarea = idTarea;
        this.nombreTarea = nombreTarea;
        this.estado = estadoInicial;
        this.observadores = new ArrayList<>();
    }

    public String getIdTarea() {
        return idTarea;
    }

    public String getNombreTarea() {
        return nombreTarea;
    }

    public String getEstado() {
        return estado;
    }

    @Override
    public void registrarObservador(ObservadorTarea o) {
        observadores.add(o);
        System.out.println("[SISTEMA] Modulo oyente registrado en la tarea: " + idTarea);
    }

    @Override
    public void desvincularObservador(ObservadorTarea o) {
        observadores.remove(o);
        System.out.println("[SISTEMA] Modulo oyente desvinculado de la tarea: " + idTarea);
    }

    @Override
    public void notificarObservadores() {
        for (ObservadorTarea o : observadores) {
            o.actualizarEstado(idTarea, nombreTarea, estado);
        }
    }

    // Refactorizacion: La tarea solo gestiona su estado y notifica
    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        System.out.println("\n[TAREA " + idTarea + "] Estado actualizado a: '" + estado + "'");
        notificarObservadores();
    }
}

// 4. Observadores Concretos (Modulos independientes)
class ServicioNotificacionCorreo implements ObservadorTarea {
    @Override
    public void actualizarEstado(String idTarea, String nombreTarea, String nuevoEstado) {
        System.out.println("[CORREO ELECTRONICO] Enviando aviso -> Tarea '" + nombreTarea + "' (" + idTarea + ") cambio a estado: " + nuevoEstado);
    }
}

class ModuloEstadisticas implements ObservadorTarea {
    @Override
    public void actualizarEstado(String idTarea, String nombreTarea, String nuevoEstado) {
        System.out.println("[MODULO ESTADISTICAS] Recalculando metricas del proyecto tras cambio en tarea: " + idTarea + " [" + nuevoEstado + "]");
    }
}

class ModuloBitacoraProyectos implements ObservadorTarea {
    @Override
    public void actualizarEstado(String idTarea, String nombreTarea, String nuevoEstado) {
        System.out.println("[BITACORA HISTORICA] Guardando registro de auditoria para tarea: " + idTarea + " -> Nuevo estado: " + nuevoEstado);
    }
}

// 5. Clase Principal Ejecutable
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   REFACTORIZACION GESTION DE TAREAS - OBSERVER   ");
        System.out.println("==================================================\n");

        Tarea tareaPrincipal = new Tarea("TAR-204", "Disenar arquitectura de base de datos", "Pendiente");

        ObservadorTarea correo = new ServicioNotificacionCorreo();
        ObservadorTarea estadisticas = new ModuloEstadisticas();
        ObservadorTarea bitacora = new ModuloBitacoraProyectos();

        System.out.println("--- Suscribiendo modulos oyentes ---");
        tareaPrincipal.registrarObservador(correo);
        tareaPrincipal.registrarObservador(estadisticas);
        tareaPrincipal.registrarObservador(bitacora);

        // Cambio 1: De Pendiente a En Progreso
        tareaPrincipal.cambiarEstado("En Progreso");

        // Cambio 2: De En Progreso a Completada
        tareaPrincipal.cambiarEstado("Completada");

        // Desvincular correo y realizar otro cambio
        System.out.println("\n--- Desvinculando Servicio de Correo ---");
        tareaPrincipal.desvincularObservador(correo);

        // Cambio 3: En Revision
        tareaPrincipal.cambiarEstado("En Revision");
    }
}