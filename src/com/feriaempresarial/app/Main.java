package com.feriaempresarial.app;

import com.feriaempresarial.modelo.TamanoStand;
import com.feriaempresarial.servicio.GestorFeria;

import java.util.Scanner;

/**
 * Punto de entrada de la aplicación. Ofrece un menú de consola para
 * ejercitar todos los requisitos funcionales del proyecto "Feria Empresarial":
 * registro/edición/eliminación de empresas y visitantes, gestión de stands,
 * comentarios y los tres reportes solicitados.
 */
public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final GestorFeria gestor = new GestorFeria();

    public static void main(String[] args) {
        cargarDatosDeEjemplo();
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");
            procesarOpcion(opcion);
        } while (opcion != 0);
        System.out.println("¡Gracias por usar el sistema de Feria Empresarial!");
    }

    private static void mostrarMenu() {
        System.out.println("\n===== FERIA EMPRESARIAL =====");
        System.out.println("1. Registrar empresa");
        System.out.println("2. Editar empresa");
        System.out.println("3. Eliminar empresa");
        System.out.println("4. Crear stand");
        System.out.println("5. Asignar stand a empresa");
        System.out.println("6. Listar stands disponibles/ocupados");
        System.out.println("7. Registrar visitante");
        System.out.println("8. Editar visitante");
        System.out.println("9. Eliminar visitante");
        System.out.println("10. Dejar comentario/calificación en un stand");
        System.out.println("11. Reporte: empresas y stands asignados");
        System.out.println("12. Reporte: visitantes y stands visitados");
        System.out.println("13. Reporte: calificación promedio por stand");
        System.out.println("0. Salir");
    }

    private static void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1 -> registrarEmpresa();
            case 2 -> editarEmpresa();
            case 3 -> eliminarEmpresa();
            case 4 -> crearStand();
            case 5 -> asignarStand();
            case 6 -> listarStands();
            case 7 -> registrarVisitante();
            case 8 -> editarVisitante();
            case 9 -> eliminarVisitante();
            case 10 -> dejarComentario();
            case 11 -> System.out.println(gestor.generarReporteEmpresas());
            case 12 -> System.out.println(gestor.generarReporteVisitantes());
            case 13 -> System.out.println(gestor.generarReporteCalificaciones());
            case 0 -> System.out.println("Saliendo...");
            default -> System.out.println("Opción inválida.");
        }
    }

    private static void registrarEmpresa() {
        String nombre = leerTexto("Nombre de la empresa: ");
        String sector = leerTexto("Sector: ");
        String correo = leerTexto("Correo electrónico: ");
        gestor.registrarEmpresa(nombre, sector, correo);
        System.out.println("Empresa registrada correctamente.");
    }

    private static void editarEmpresa() {
        String actual = leerTexto("Nombre actual de la empresa a editar: ");
        String nuevoNombre = leerTexto("Nuevo nombre: ");
        String nuevoSector = leerTexto("Nuevo sector: ");
        String nuevoCorreo = leerTexto("Nuevo correo: ");
        boolean ok = gestor.editarEmpresa(actual, nuevoNombre, nuevoSector, nuevoCorreo);
        System.out.println(ok ? "Empresa actualizada." : "No se encontró la empresa.");
    }

    private static void eliminarEmpresa() {
        String nombre = leerTexto("Nombre de la empresa a eliminar: ");
        boolean ok = gestor.eliminarEmpresa(nombre);
        System.out.println(ok ? "Empresa eliminada." : "No se encontró la empresa.");
    }

    private static void crearStand() {
        int numero = leerEntero("Número del stand: ");
        String ubicacion = leerTexto("Ubicación (ej. Pabellón A, Stand 10): ");
        System.out.println("Tamaño: 1) PEQUENO  2) MEDIANO  3) GRANDE");
        int opTamano = leerEntero("Seleccione tamaño: ");
        TamanoStand tamano = switch (opTamano) {
            case 1 -> TamanoStand.PEQUENO;
            case 2 -> TamanoStand.MEDIANO;
            default -> TamanoStand.GRANDE;
        };
        try {
            gestor.crearStand(numero, ubicacion, tamano);
            System.out.println("Stand creado correctamente.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void asignarStand() {
        String empresa = leerTexto("Nombre de la empresa: ");
        int numero = leerEntero("Número de stand a asignar: ");
        boolean ok = gestor.asignarStand(empresa, numero);
        System.out.println(ok ? "Stand asignado correctamente." : "No se pudo asignar (revise datos y disponibilidad).");
    }

    private static void listarStands() {
        System.out.println("-- Disponibles --");
        gestor.listarStandsDisponibles().forEach(System.out::println);
        System.out.println("-- Ocupados --");
        gestor.listarStandsOcupados().forEach(System.out::println);
    }

    private static void registrarVisitante() {
        String nombre = leerTexto("Nombre del visitante: ");
        String id = leerTexto("Identificación (cédula/pasaporte): ");
        String correo = leerTexto("Correo electrónico: ");
        gestor.registrarVisitante(nombre, id, correo);
        System.out.println("Visitante registrado correctamente.");
    }

    private static void editarVisitante() {
        String idActual = leerTexto("Identificación del visitante a editar: ");
        String nuevoNombre = leerTexto("Nuevo nombre: ");
        String nuevoCorreo = leerTexto("Nuevo correo: ");
        boolean ok = gestor.editarVisitante(idActual, nuevoNombre, nuevoCorreo);
        System.out.println(ok ? "Visitante actualizado." : "No se encontró el visitante.");
    }

    private static void eliminarVisitante() {
        String id = leerTexto("Identificación del visitante a eliminar: ");
        boolean ok = gestor.eliminarVisitante(id);
        System.out.println(ok ? "Visitante eliminado." : "No se encontró el visitante.");
    }

    private static void dejarComentario() {
        String id = leerTexto("Identificación del visitante: ");
        int numero = leerEntero("Número de stand visitado: ");
        int calificacion = leerEntero("Calificación (1 a 5 estrellas): ");
        String texto = leerTexto("Comentario: ");
        try {
            gestor.registrarComentario(id, numero, calificacion, texto);
            System.out.println("Comentario registrado.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine();
    }

    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextInt()) {
            System.out.print("Por favor ingrese un número válido: ");
            sc.next();
        }
        int valor = sc.nextInt();
        sc.nextLine(); // limpiar el salto de línea pendiente
        return valor;
    }

    /**
     * Carga algunos datos de ejemplo para que el evaluador pueda probar
     * los reportes inmediatamente sin tener que registrar todo a mano.
     */
    private static void cargarDatosDeEjemplo() {
        gestor.registrarEmpresa("TechCorp", "Tecnología", "contacto@techcorp.com");
        gestor.registrarEmpresa("SaludVital", "Salud", "info@saludvital.com");
        gestor.crearStand(10, "Pabellón A, Stand 10", TamanoStand.GRANDE);
        gestor.crearStand(11, "Pabellón A, Stand 11", TamanoStand.MEDIANO);
        gestor.asignarStand("TechCorp", 10);
        gestor.registrarVisitante("Ana Gómez", "CC1001", "ana.gomez@mail.com");
        gestor.registrarComentario("CC1001", 10, 5, "Excelente atención y demo del producto.");
        System.out.println("Datos de ejemplo cargados (2 empresas, 2 stands, 1 visitante, 1 comentario).");
    }
}
