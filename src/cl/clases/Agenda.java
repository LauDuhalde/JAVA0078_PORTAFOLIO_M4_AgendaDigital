package cl.clases;

import java.util.ArrayList;

/**
 * La clase {@code Agenda} gestiona una lista de tareas.
 * Permite agregar nuevas tareas, listarlas, filtrarlas por estado,
 * buscarlas por su identificador único y marcarlas como completadas.
 * 
 * @author Laura Duhalde
 */
public class Agenda {
    private ArrayList<Tarea> listaDeTareas = new ArrayList<>();

    /**
     * Agrega una nueva tarea a la agenda si no existe previamente.
     *
     * @param tarea la {@link Tarea} a agregar
     */
    public void agregarTarea(Tarea tarea) {
        boolean tareaExiste = false;
        for (Tarea t : listaDeTareas) {
            if (t.equals(tarea)) {
                System.out.println("La tarea ya existe en la agenda");
                tareaExiste = true;
                break;
            }
        }
        if (!tareaExiste) {
            listaDeTareas.add(tarea);
            System.out.println("Tarea agregada exitosamente");
        }
    }

    /**
     * Lista todas las tareas de la agenda en consola.
     */
    public void listarTareas() {
        for (Tarea tarea : listaDeTareas) {
            System.out.println(tarea);
        }
    }

    /**
     * Filtra y muestra en consola las tareas según su estado.
     *
     * @param estado estado de la tarea a filtrar (ejemplo: "pendiente" o "completada")
     */
    public void filtrarTareas(String estado) {
        for (Tarea tarea : listaDeTareas) {
            if (tarea.getEstado().equals(estado)) {
                System.out.println(tarea);
            }
        }
    }

    /**
     * Busca una tarea por su identificador único.
     *
     * @param id el identificador de la tarea
     * @return la {@link Tarea} encontrada o {@code null} si no existe
     */
    public Tarea buscarTarea(String id) {
        Tarea tareaEncontrada = null;
        for (Tarea tarea : listaDeTareas) {
            if (tarea.getId().equalsIgnoreCase(id)) {
                tareaEncontrada = tarea;
                break;
            }
        }
        return tareaEncontrada;
    }

    /**
     * Marca una tarea como completada si existe.
     *
     * @param id el identificador de la tarea
     */
    public void marcarTareaCompletada(String id) {
        Tarea tarea = buscarTarea(id);
        if (tarea != null) {
            tarea.setEstado("completada");
            System.out.println("Tarea completada");
        } else {
            System.out.println("Tarea no encontrada");
        }
    }
}
