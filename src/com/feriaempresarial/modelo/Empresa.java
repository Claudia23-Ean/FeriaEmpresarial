package com.feriaempresarial.modelo;

/**
 * Representa una empresa participante en la feria empresarial.
 * Cada empresa puede tener asignado, como máximo, un {@link Stand}.
 */
public class Empresa {

    private String nombre;
    private String sector;
    private String correoElectronico;
    private Stand standAsignado; // null si aún no tiene stand asignado

    public Empresa(String nombre, String sector, String correoElectronico) {
        this.nombre = nombre;
        this.sector = sector;
        this.correoElectronico = correoElectronico;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public Stand getStandAsignado() {
        return standAsignado;
    }

    /**
     * Asigna un stand a esta empresa. Se usa desde
     * {@link com.feriaempresarial.servicio.GestorFeria#asignarStand}
     * para mantener sincronizados ambos lados de la asociación.
     */
    public void setStandAsignado(Stand standAsignado) {
        this.standAsignado = standAsignado;
    }

    /**
     * Devuelve una representación legible de la información de la empresa,
     * usada por los reportes de {@link com.feriaempresarial.servicio.GestorFeria}.
     */
    public String mostrarInfo() {
        String stand = (standAsignado == null)
                ? "sin stand asignado"
                : "Stand #" + standAsignado.getNumero() + " (" + standAsignado.getUbicacion() + ")";
        return String.format("%-20s | %-15s | %-25s | %s", nombre, sector, correoElectronico, stand);
    }

    @Override
    public String toString() {
        return nombre + " (" + sector + ")";
    }
}
