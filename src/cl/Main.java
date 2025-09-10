package cl;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

import cl.clases.Agenda;
import cl.clases.Tarea;

/**
 * Clase principal que ejecuta la aplicación de Agenda.
 * Permite interactuar mediante un menú en consola
 * para gestionar tareas (agregar, listar, filtrar y marcar completadas).
 * 
 * <p>Al iniciar, se cargan 5 tareas de ejemplo.</p>
 * 
 * @author Laura Duhalde
 */
public class Main {
    /**
     * Método principal que inicia la aplicación.
     *
     * @param args argumentos de la línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        Agenda agenda = new Agenda();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");

        // Cargar 5 tareas iniciales
        try {
            agenda.agregarTarea(new Tarea("T001", "Reunión con cliente", sdf.parse("05/09/2025 10:30"), "pendiente"));
            agenda.agregarTarea(new Tarea("T002", "Enviar informe semanal", sdf.parse("06/09/2025 14:00"), "pendiente"));
            agenda.agregarTarea(new Tarea("T003", "Capacitación interna", sdf.parse("07/09/2025 09:00"), "completada"));
            agenda.agregarTarea(new Tarea("T004", "Presentación de proyecto", sdf.parse("10/09/2025 11:15"), "pendiente"));
            agenda.agregarTarea(new Tarea("T005", "Actualizar documentación", sdf.parse("12/09/2025 16:45"), "pendiente"));
        } catch (ParseException e) {
            System.out.println("Error al cargar tareas iniciales: " + e.getMessage());
        }

        Scanner scanner = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("\n===== MENÚ =====");
            System.out.println("1. Agregar tarea");
            System.out.println("2. Listar tareas");
            System.out.println("3. Filtrar tareas por estado");
            System.out.println("4. Marcar tarea como completada");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    try {
                        System.out.print("Ingrese ID de la tarea: ");
                        String id = scanner.nextLine();

                        System.out.print("Ingrese descripción: ");
                        String descripcion = scanner.nextLine();

                        System.out.print("Ingrese fecha (dd/MM/yyyy HH:mm): ");
                        String fechaStr = scanner.nextLine();
                        Date fecha = sdf.parse(fechaStr);

                        String estado = "pendiente";
                        Tarea tarea = new Tarea(id, descripcion, fecha, estado);
                        agenda.agregarTarea(tarea);

                    } catch (ParseException e) {
                        System.out.println("Formato de fecha inválido. Use dd/MM/yyyy HH:mm");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error al crear la tarea: " + e.getMessage());
                    }
                    break;
                case 2:
                    agenda.listarTareas();
                    break;
                case 3:
                    System.out.print("Ingrese estado a filtrar (pendiente/completada): ");
                    String estado = scanner.nextLine();
                    agenda.filtrarTareas(estado);
                    break;
                case 4:
                    System.out.print("Ingrese ID de la tarea a marcar como completada: ");
                    String id = scanner.nextLine();
                    agenda.marcarTareaCompletada(id);
                    break;
                case 5:
                    System.out.println("Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 5);

        scanner.close();
    }
}