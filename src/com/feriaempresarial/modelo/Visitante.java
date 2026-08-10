package com.feriaempresarial.modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa a un visitante registrado en la feria.
 * Cada visitante puede visitar varios stands y dejar un {@link Comentario}
 * en cada uno de ellos.
 */
public class Visitante {

    private String nombre;
    private String identificacion;
    private String correoElectronico;
    private List<Stand> standsVisitados;

    public Visitante(String nombre, String identificacion, String correoElectronico) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.correoElectronico = correoElectronico;
        this.standsVisitados = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public List<Stand> getStandsVisitados() {
        return standsVisitados;
    }

    /**
     * Registra la visita de este visitante a un stand.
     */
    public void visitarStand(Stand stand) {
        if (!standsVisitados.contains(stand)) {
            standsVisitados.add(stand);
        }
    }

    /**
     * Crea y deja un comentario sobre un stand ya visitado, y lo
     * agrega automáticamente al historial del stand (composición:
     * el comentario nace ligado a este visitante y a ese stand).
     */
    public Comentario dejarComentario(Stand stand, int calificacion, String texto) {
        visitarStand(stand);
        Comentario comentario = new Comentario(this, calificacion, texto);
        stand.agregarComentario(comentario);
        return comentario;
    }

    @Override
    public String toString() {
        return nombre + " (" + identificacion + ")";
    }
}
