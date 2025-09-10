# JAVA0078_PORTAFOLIO_M4_AgendaDigital

Este proyecto corresponde a una **Agenda Digital en Java** que permite
gestionar tareas con fecha, descripción y estado.\
Forma parte del portafolio del módulo 4 y está desarrollado en **Java 21** con JUnit 5 para pruebas unitarias.

---

## Estructura del Proyecto

    JAVA0078_PORTAFOLIO_M4_AgendaDigital/
    │── src/
    │   └── cl/
    │       ├── Main.java
    │       └── clases/
    │           ├── Agenda.java
    │           └── Tarea.java
    │       └── test/
    │           └── AgendaTest.java
    │
    │── pruebas.png
    │── README.md
    └── Ventajas de java.pdf

---

## Requisitos previos

-   **Java JDK 21** o superior instalado
-   **JUnit 5** para la ejecución de pruebas
-   Un **IDE** como Eclipse/STS o IntelliJ IDEA

---

## Compilación y ejecución con IDE

1.  Clonar o descargar el proyecto.
2.  Abrir la carpeta del proyecto en tu IDE preferido.
3.  Compilar el proyecto desde el IDE.
4.  Ejecutar la clase `Main.java` ubicada en `src/cl/Main.java`.
5.  Interactuar con el menú de la aplicación.

---

## Ejecución de pruebas unitarias

1.  Abrir el proyecto en el IDE.
2.  Asegurarse de que **JUnit 5** esté configurado en el proyecto.
3.  Navegar hasta `cl.test.AgendaTest`.
4.  Ejecutar las pruebas con la opción **Run as JUnit Test** (en
    Eclipse/STS) o **Run 'AgendaTest'** (en IntelliJ).

---

## Generar documentación Javadoc

Desde la raíz del proyecto, ejecutar:

``` bash
javadoc -d docs -sourcepath src -subpackages cl
```

Esto generará la documentación en la carpeta `docs/`.

---

## Ejemplo de uso de la aplicación

1. Al iniciar la aplicación, se crean 5 tareas y se agregan a la agenda.
2. El menú permite:  
   - Agregar tarea
   - Listar tareas
   - Filtrar tareas por estado
   - Marcar tarea como completada
   - Salir 

```
Tarea agregada exitosamente
Tarea agregada exitosamente
Tarea agregada exitosamente
Tarea agregada exitosamente
Tarea agregada exitosamente

===== MENÚ =====
1. Agregar tarea
2. Listar tareas
3. Filtrar tareas por estado
4. Marcar tarea como completada
5. Salir
Seleccione una opción: 2
Tarea [id=T001, descripción=Reunión con cliente, fecha=Fri Sep 05 10:30:00 CLT 2025, estado=pendiente]
Tarea [id=T002, descripción=Enviar informe semanal, fecha=Sat Sep 06 14:00:00 CLT 2025, estado=pendiente]
Tarea [id=T003, descripción=Capacitación interna, fecha=Sun Sep 07 09:00:00 CLST 2025, estado=completada]
Tarea [id=T004, descripción=Presentación de proyecto, fecha=Wed Sep 10 11:15:00 CLST 2025, estado=pendiente]
Tarea [id=T005, descripción=Actualizar documentación, fecha=Fri Sep 12 16:45:00 CLST 2025, estado=pendiente]

===== MENÚ =====
1. Agregar tarea
2. Listar tareas
3. Filtrar tareas por estado
4. Marcar tarea como completada
5. Salir
Seleccione una opción: 1
Ingrese ID de la tarea: T001
Ingrese descripción: Reunión con cliente
Ingrese fecha (dd/MM/yyyy HH:mm): 05/09/2025 10:30
La tarea ya existe en la agenda

===== MENÚ =====
1. Agregar tarea
2. Listar tareas
3. Filtrar tareas por estado
4. Marcar tarea como completada
5. Salir
Seleccione una opción: 3
Ingrese estado a filtrar (pendiente/completada): pendiente
Tarea [id=T001, descripción=Reunión con cliente, fecha=Fri Sep 05 10:30:00 CLT 2025, estado=pendiente]
Tarea [id=T002, descripción=Enviar informe semanal, fecha=Sat Sep 06 14:00:00 CLT 2025, estado=pendiente]
Tarea [id=T004, descripción=Presentación de proyecto, fecha=Wed Sep 10 11:15:00 CLST 2025, estado=pendiente]
Tarea [id=T005, descripción=Actualizar documentación, fecha=Fri Sep 12 16:45:00 CLST 2025, estado=pendiente]

===== MENÚ =====
1. Agregar tarea
2. Listar tareas
3. Filtrar tareas por estado
4. Marcar tarea como completada
5. Salir
Seleccione una opción: 3
Ingrese estado a filtrar (pendiente/completada): completada
Tarea [id=T003, descripción=Capacitación interna, fecha=Sun Sep 07 09:00:00 CLST 2025, estado=completada]

===== MENÚ =====
1. Agregar tarea
2. Listar tareas
3. Filtrar tareas por estado
4. Marcar tarea como completada
5. Salir
Seleccione una opción: 4
Ingrese ID de la tarea a marcar como completada: T001
Tarea completada

===== MENÚ =====
1. Agregar tarea
2. Listar tareas
3. Filtrar tareas por estado
4. Marcar tarea como completada
5. Salir
Seleccione una opción: 1
Ingrese ID de la tarea: T006
Ingrese descripción: Reunión
Ingrese fecha (dd/MM/yyyy HH:mm): 17/09/2025 09:30
Tarea agregada exitosamente

===== MENÚ =====
1. Agregar tarea
2. Listar tareas
3. Filtrar tareas por estado
4. Marcar tarea como completada
5. Salir
Seleccione una opción: 2
Tarea [id=T001, descripción=Reunión con cliente, fecha=Fri Sep 05 10:30:00 CLT 2025, estado=completada]
Tarea [id=T002, descripción=Enviar informe semanal, fecha=Sat Sep 06 14:00:00 CLT 2025, estado=pendiente]
Tarea [id=T003, descripción=Capacitación interna, fecha=Sun Sep 07 09:00:00 CLST 2025, estado=completada]
Tarea [id=T004, descripción=Presentación de proyecto, fecha=Wed Sep 10 11:15:00 CLST 2025, estado=pendiente]
Tarea [id=T005, descripción=Actualizar documentación, fecha=Fri Sep 12 16:45:00 CLST 2025, estado=pendiente]
Tarea [id=T006, descripción=Reunión, fecha=Wed Sep 17 09:30:00 CLST 2025, estado=pendiente]

===== MENÚ =====
1. Agregar tarea
2. Listar tareas
3. Filtrar tareas por estado
4. Marcar tarea como completada
5. Salir
Seleccione una opción: 5
Hasta luego!
```

---

## Autor

- Laura Duhalde
