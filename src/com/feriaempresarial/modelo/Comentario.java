package com.feriaempresarial.modelo;

import java.time.LocalDate;

/**
 * Representa un comentario y calificación que un {@link Visitante}
 * deja sobre un {@link Stand} que visitó.
 *
 * Relación de composición con Visitante: un Comentario no tiene sentido
 * sin el visitante que lo escribió, por eso guarda la referencia completa
 * al objeto (no solo el nombre como texto suelto).
 */
public class Comentario {

    private Visitante visitante;
    private LocalDate fecha;
    private int calificacion; // de 1 a 5 estrellas
    private String texto;

    public Comentario(Visitante visitante, int calificacion, String texto) {
        if (calificacion < 1 || calificacion > 5) {
            throw new IllegalArgumentException("La calificación debe estar entre 1 y 5 estrellas");
        }
        this.visitante = visitante;
        this.fecha = LocalDate.now();
        this.calificacion = calificacion;
        this.texto = texto;
    }

    public Visitante getVisitante() {
        return visitante;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public int getCalificacion() {
        return calificacion;
    }

    public String getTexto() {
        return texto;
    }

    /**
     * Devuelve una representación legible del comentario para los reportes.
     */
    public String mostrar() {
        return String.format("[%s] %s - %d estrellas: \"%s\" (%s)",
                fecha, visitante.getNombre(), calificacion, texto, visitante.getIdentificacion());
    }

    @Override
    public String toString() {
        return mostrar();
    }
}
