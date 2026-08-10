package com.feriaempresarial.servicio;

import com.feriaempresarial.modelo.Comentario;
import com.feriaempresarial.modelo.Empresa;
import com.feriaempresarial.modelo.Stand;
import com.feriaempresarial.modelo.TamanoStand;
import com.feriaempresarial.modelo.Visitante;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase gestora que corresponde a "FeriaEmpresarial" en el diagrama de clases.
 * Centraliza el registro, edición, eliminación e interacción entre
 * Empresa, Stand, Visitante y Comentario, además de los reportes exigidos
 * por el enunciado.
 *
 * Relación de agregación con Empresa, Stand y Visitante: la feria administra
 * estas listas, pero los objetos podrían seguir existiendo fuera de ella.
 */
public class GestorFeria {

    private List<Empresa> empresas;
    private List<Stand> stands;
    private List<Visitante> visitantes;

    public GestorFeria() {
        this.empresas = new ArrayList<>();
        this.stands = new ArrayList<>();
        this.visitantes = new ArrayList<>();
    }

    // ---------------------------------------------------------------
    // Requisito 1: Registro de empresas (crear, editar, eliminar)
    // ---------------------------------------------------------------

    public Empresa registrarEmpresa(String nombre, String sector, String correo) {
        Empresa empresa = new Empresa(nombre, sector, correo);
        empresas.add(empresa);
        return empresa;
    }

    public boolean editarEmpresa(String nombreActual, String nuevoNombre, String nuevoSector, String nuevoCorreo) {
        Empresa empresa = buscarEmpresaPorNombre(nombreActual);
        if (empresa == null) {
            return false;
        }
        empresa.setNombre(nuevoNombre);
        empresa.setSector(nuevoSector);
        empresa.setCorreoElectronico(nuevoCorreo);
        return true;
    }

    public boolean eliminarEmpresa(String nombre) {
        Empresa empresa = buscarEmpresaPorNombre(nombre);
        if (empresa == null) {
            return false;
        }
        if (empresa.getStandAsignado() != null) {
            empresa.getStandAsignado().liberar();
        }
        empresas.remove(empresa);
        return true;
    }

    public Empresa buscarEmpresaPorNombre(String nombre) {
        for (Empresa e : empresas) {
            if (e.getNombre().equalsIgnoreCase(nombre)) {
                return e;
            }
        }
        return null;
    }

    // ---------------------------------------------------------------
    // Requisito 2: Gestión de stands
    // ---------------------------------------------------------------

    public Stand crearStand(int numero, String ubicacion, TamanoStand tamano) {
        if (buscarStandPorNumero(numero) != null) {
            throw new IllegalArgumentException("Ya existe un stand con el número " + numero);
        }
        Stand stand = new Stand(numero, ubicacion, tamano);
        stands.add(stand);
        return stand;
    }

    /**
     * Asigna un stand disponible a una empresa, sincronizando ambos lados
     * de la asociación Empresa-Stand.
     */
    public boolean asignarStand(String nombreEmpresa, int numeroStand) {
        Empresa empresa = buscarEmpresaPorNombre(nombreEmpresa);
        Stand stand = buscarStandPorNumero(numeroStand);
        if (empresa == null || stand == null || !stand.estaDisponible()) {
            return false;
        }
        stand.asignarEmpresa(empresa);
        empresa.setStandAsignado(stand);
        return true;
    }

    public Stand buscarStandPorNumero(int numero) {
        for (Stand s : stands) {
            if (s.getNumero() == numero) {
                return s;
            }
        }
        return null;
    }

    public List<Stand> listarStandsDisponibles() {
        List<Stand> disponibles = new ArrayList<>();
        for (Stand s : stands) {
            if (s.estaDisponible()) {
                disponibles.add(s);
            }
        }
        return disponibles;
    }

    public List<Stand> listarStandsOcupados() {
        List<Stand> ocupados = new ArrayList<>();
        for (Stand s : stands) {
            if (!s.estaDisponible()) {
                ocupados.add(s);
            }
        }
        return ocupados;
    }

    // ---------------------------------------------------------------
    // Requisito 3: Registro de visitantes (crear, editar, eliminar)
    // ---------------------------------------------------------------

    public Visitante registrarVisitante(String nombre, String identificacion, String correo) {
        Visitante visitante = new Visitante(nombre, identificacion, correo);
        visitantes.add(visitante);
        return visitante;
    }

    public boolean editarVisitante(String idActual, String nuevoNombre, String nuevoCorreo) {
        Visitante visitante = buscarVisitantePorIdentificacion(idActual);
        if (visitante == null) {
            return false;
        }
        visitante.setNombre(nuevoNombre);
        visitante.setCorreoElectronico(nuevoCorreo);
        return true;
    }

    public boolean eliminarVisitante(String identificacion) {
        Visitante visitante = buscarVisitantePorIdentificacion(identificacion);
        if (visitante == null) {
            return false;
        }
        visitantes.remove(visitante);
        return true;
    }

    public Visitante buscarVisitantePorIdentificacion(String identificacion) {
        for (Visitante v : visitantes) {
            if (v.getIdentificacion().equalsIgnoreCase(identificacion)) {
                return v;
            }
        }
        return null;
    }

    // ---------------------------------------------------------------
    // Requisito 4: Interacción visitante - stand (comentarios)
    // ---------------------------------------------------------------

    /**
     * Un visitante deja un comentario/calificación sobre un stand visitado.
     */
    public Comentario registrarComentario(String identificacionVisitante, int numeroStand,
                                           int calificacion, String texto) {
        Visitante visitante = buscarVisitantePorIdentificacion(identificacionVisitante);
        Stand stand = buscarStandPorNumero(numeroStand);
        if (visitante == null || stand == null) {
            throw new IllegalArgumentException("Visitante o stand no encontrado");
        }
        return visitante.dejarComentario(stand, calificacion, texto);
    }

    // ---------------------------------------------------------------
    // Requisito 5: Reportes
    // ---------------------------------------------------------------

    /**
     * Reporte de empresas registradas y su stand asignado.
     */
    public String generarReporteEmpresas() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== REPORTE DE EMPRESAS Y STANDS ASIGNADOS ===\n");
        if (empresas.isEmpty()) {
            sb.append("No hay empresas registradas.\n");
        }
        for (Empresa e : empresas) {
            sb.append(e.mostrarInfo()).append("\n");
        }
        return sb.toString();
    }

    /**
     * Reporte de visitantes registrados y los stands que han visitado.
     */
    public String generarReporteVisitantes() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== REPORTE DE VISITANTES Y STANDS VISITADOS ===\n");
        if (visitantes.isEmpty()) {
            sb.append("No hay visitantes registrados.\n");
        }
        for (Visitante v : visitantes) {
            sb.append(v.getNombre()).append(" (").append(v.getIdentificacion()).append("): ");
            if (v.getStandsVisitados().isEmpty()) {
                sb.append("ningún stand visitado aún");
            } else {
                List<String> nombres = new ArrayList<>();
                for (Stand s : v.getStandsVisitados()) {
                    nombres.add("#" + s.getNumero());
                }
                sb.append(String.join(", ", nombres));
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    /**
     * Reporte de calificación promedio de cada stand, basado en los
     * comentarios dejados por los visitantes.
     */
    public String generarReporteCalificaciones() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== REPORTE DE CALIFICACIÓN PROMEDIO POR STAND ===\n");
        if (stands.isEmpty()) {
            sb.append("No hay stands registrados.\n");
        }
        for (Stand s : stands) {
            String promedio = s.getComentarios().isEmpty()
                    ? "sin comentarios"
                    : String.format("%.2f / 5.0 (%d comentarios)", s.calificacionPromedio(), s.getComentarios().size());
            sb.append(s).append(" -> ").append(promedio).append("\n");
        }
        return sb.toString();
    }

    // ---------------------------------------------------------------
    // Getters de las listas (uso interno del menú / pruebas)
    // ---------------------------------------------------------------

    public List<Empresa> getEmpresas() {
        return empresas;
    }

    public List<Stand> getStands() {
        return stands;
    }

    public List<Visitante> getVisitantes() {
        return visitantes;
    }
}
