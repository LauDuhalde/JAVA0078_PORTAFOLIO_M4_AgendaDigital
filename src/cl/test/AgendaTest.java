package cl.test;

import static org.junit.jupiter.api.Assertions.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import cl.clases.Agenda;
import cl.clases.Tarea;
/**
 * Pruebas unitarias para la clase {@link Agenda}.
 * 
 * @author Laura Duhalde
 */
class AgendaTest {
	private Agenda agenda;
    private Tarea tarea1;
    private Tarea tarea2;
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    @BeforeEach
    void setUp() throws ParseException {
    	//Se inicializa un inventario con productos base Televisor y Refrigerador
        agenda = new Agenda();
        tarea1 = new Tarea("T001", "Reunión", sdf.parse("05/09/2025 10:30"), "pendiente");
        tarea2 = new Tarea("T002", "Informe semanal", sdf.parse("06/09/2025 14:00"), "completada");
        
        agenda.agregarTarea(tarea1);
        agenda.agregarTarea(tarea2);
        
    }
    @Test
    void testAgregarTareaNueva() throws ParseException {
        Tarea tarea3 = new Tarea("T003", "Capacitación interna", sdf.parse("07/09/2025 09:00"), "completada");
        agenda.agregarTarea(tarea3);
        assertEquals(tarea3, agenda.buscarTarea("T003"));
    }
    
    @Test
    void testAgregarTareaExistente() {
    	// Redirigir salida estándar a un buffer temporal
        java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));
        
    	// Ejecutar método
        agenda.agregarTarea(tarea1);

        // Restaurar salida estándar
        System.setOut(System.out);

        // Verificar que la salida contiene los productos esperados
        String salida = outContent.toString();
        assertTrue(salida.contains("La tarea ya existe en la agenda"));
    }
    
    @Test
    void testListarTareas() {
        // Redirigir salida estándar a un buffer temporal
        java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));

        // Ejecutar método
        agenda.listarTareas();

        // Restaurar salida estándar
        System.setOut(System.out);

        // Verificar que la salida contiene los productos esperados
        String salida = outContent.toString();
        assertTrue(salida.contains("Reunión"));
        assertTrue(salida.contains("Informe semanal"));
    }
    
    @Test
    void testFiltrarTareasCompletadas() {
    	// Redirigir salida estándar a un buffer temporal
        java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));

        // Ejecutar método
        agenda.filtrarTareas("completada");

        // Restaurar salida estándar
        System.setOut(System.out);

        // Verificar que la salida contiene los productos esperados
        String salida = outContent.toString();
        assertFalse(salida.contains("pendiente"));
    }
    
    @Test
    void testFiltrarTareasPendientes() {
    	// Redirigir salida estándar a un buffer temporal
        java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));

        // Ejecutar método
        agenda.filtrarTareas("pendiente");

        // Restaurar salida estándar
        System.setOut(System.out);

        // Verificar que la salida contiene los productos esperados
        String salida = outContent.toString();
        assertFalse(salida.contains("completada"));
    }
    
    @Test
    void testMarcarTareaExistenteCompletada() {
    	// Redirigir salida estándar a un buffer temporal
        java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));

        // Ejecutar método
        agenda.marcarTareaCompletada("T001");

        // Restaurar salida estándar
        System.setOut(System.out);

        // Verificar que la salida contiene los productos esperados
        String salida = outContent.toString();
        assertTrue(salida.contains("Tarea completada"));
    }
    
    @Test
    void testMarcarTareaInexistenteCompletada() {
    	// Redirigir salida estándar a un buffer temporal
        java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));

        // Ejecutar método
        agenda.marcarTareaCompletada("T999");

        // Restaurar salida estándar
        System.setOut(System.out);

        // Verificar que la salida contiene los productos esperados
        String salida = outContent.toString();
        assertTrue(salida.contains("Tarea no encontrada"));
    }

}
