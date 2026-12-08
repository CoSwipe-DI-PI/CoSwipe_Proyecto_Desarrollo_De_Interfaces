/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Felipe Jimenez
 */

public class Participante {
    //POJO
    private int id;
    private String nombre;     // nick o "Invitado"
    private String pinSala;    // sala en la que está
    private boolean anfitrion; // true si creó la sala

    public Participante() {
    }

    public Participante(int id, String nombre, String pinSala, boolean anfitrion) {
        this.id = id;
        this.nombre = nombre;
        this.pinSala = pinSala;
        this.anfitrion = anfitrion;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getPinSala() { return pinSala; }
    public void setPinSala(String pinSala) { this.pinSala = pinSala; }

    public boolean isAnfitrion() { return anfitrion; }
    public void setAnfitrion(boolean anfitrion) { this.anfitrion = anfitrion; }

    @Override
    public String toString() {
        return "Participante{id=" + id + ", nombre=" + nombre + ", pinSala=" + pinSala + "}";
    }
}
