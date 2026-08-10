package com.feriaempresarial.modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa un stand físico dentro de la feria.
 * Un stand puede estar ocupado por, como máximo, una {@link Empresa},
 * y acumula los {@link Comentario} que los visitantes dejan sobre él.
 */
public class Stand {

    private int numero;
    private String ubicacion;
    private TamanoStand tamano;
    private Empresa empresa; // null si el stand está disponible
    private List<Comentario> comentarios;

    public Stand(int numero, String ubicacion, TamanoStand tamano) {
        this.numero = numero;
        this.ubicacion = ubicacion;
        this.tamano = tamano;
        this.comentarios = new ArrayList<>();
    }

    public int getNumero() {
        return numero;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public TamanoStand getTamano() {
        return tamano;
    }

    public void setTamano(TamanoStand tamano) {
        this.tamano = tamano;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public boolean estaDisponible() {
        return empresa == null;
    }

    /**
     * Asocia una empresa a este stand. La composición inversa
     * (empresa.setStandAsignado) la maneja el {@code GestorFeria}
     * para no duplicar la lógica de sincronización en el modelo.
     */
    public void asignarEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public void liberar() {
        this.empresa = null;
    }

    public List<Comentario> getComentarios() {
        return comentarios;
    }

    public void agregarComentario(Comentario comentario) {
        this.comentarios.add(comentario);
    }

    /**
     * Calcula el promedio de calificación (1 a 5 estrellas) de los
     * comentarios dejados en este stand. Devuelve 0.0 si no tiene comentarios.
     */
    public double calificacionPromedio() {
        if (comentarios.isEmpty()) {
            return 0.0;
        }
        int suma = 0;
        for (Comentario c : comentarios) {
            suma += c.getCalificacion();
        }
        return suma / (double) comentarios.size();
    }

    @Override
    public String toString() {
        return "Stand #" + numero + " - " + ubicacion + " (" + tamano + ")";
    }
}
