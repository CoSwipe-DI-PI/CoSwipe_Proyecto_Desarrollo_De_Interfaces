/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Felipe Jimenez
 */

public class Voto {
    //POJO
    private int id;
    private String pinSala;
    private String usuario;   // nick del participante
    private String titulo;    // título votado
    private boolean like;     // true = LIKE, false = PASS

    public Voto() {
    }

    public Voto(int id, String pinSala, String usuario, String titulo, boolean like) {
        this.id = id;
        this.pinSala = pinSala;
        this.usuario = usuario;
        this.titulo = titulo;
        this.like = like;
    }

    public int getId() {
        return id; 
    }
    public void setId(int id) {
        this.id = id; 
    }

    public String getPinSala() {
        return pinSala; 
    }
    public void setPinSala(String pinSala) {
        this.pinSala = pinSala; 
    }

    public String getUsuario() {
        return usuario; 
    }
    public void setUsuario(String usuario) {
        this.usuario = usuario; 
    }

    public String getTitulo() {
        return titulo; 
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo; 
    }

    public boolean isLike() {
        return like; 
    }
    public void setLike(boolean like) {
        this.like = like; 
    }

    @Override
    public String toString() {
        return "Voto{id=" + id + ", usuario=" + usuario + ", titulo=" + titulo + ", like=" + like + "}";
    }
}
