/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Felipe Jimenez
 */

public class Sala {
    //POJO
    private String pin;            // CampoPin (6 dígitos)
    private String categoria;      // "Pelicula", "Serie" o "Videojuego"
    private String genero;         // "Comedia", "RPG"...
    private int maxJugadores;      // BarraJugador (1 a 10)
    private int presupuestoMin;    // BarraDinero
    private int presupuestoMax;    // BarraDinero
    private boolean activa;        // PanelEstadoSala

    public Sala() {
    }

    public Sala(String pin, String categoria, String genero, int maxJugadores,
                int presupuestoMin, int presupuestoMax, boolean activa) {
        this.pin = pin;
        this.categoria = categoria;
        this.genero = genero;
        this.maxJugadores = maxJugadores;
        this.presupuestoMin = presupuestoMin;
        this.presupuestoMax = presupuestoMax;
        this.activa = activa;
    }

    public String getPin() { return pin; }
    public void setPin(String pin) { this.pin = pin; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public int getMaxJugadores() { return maxJugadores; }
    public void setMaxJugadores(int maxJugadores) { this.maxJugadores = maxJugadores; }

    public int getPresupuestoMin() { return presupuestoMin; }
    public void setPresupuestoMin(int presupuestoMin) { this.presupuestoMin = presupuestoMin; }

    public int getPresupuestoMax() { return presupuestoMax; }
    public void setPresupuestoMax(int presupuestoMax) { this.presupuestoMax = presupuestoMax; }

    public boolean isActiva() { return activa; }
    public void setActiva(boolean activa) { this.activa = activa; }

    @Override
    public String toString() {
        return "Sala{pin=" + pin + ", categoria=" + categoria + ", genero=" + genero
                + ", maxJugadores=" + maxJugadores + ", activa=" + activa + "}";
    }
}
