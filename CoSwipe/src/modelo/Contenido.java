/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author felip
 */
public class Contenido {
    //POJO
    private int id;
    private String titulo;
    private String tipo;        // "Pelicula", "Serie" o "Videojuego"
    private String genero;
    private String sinopsis;
    private double valoracion;
    private String imagenUrl;

    public Contenido() {
    }

    public Contenido(int id, String titulo, String tipo, String genero,
                     String sinopsis, double valoracion, String imagenUrl) {
        this.id = id;
        this.titulo = titulo;
        this.tipo = tipo;
        this.genero = genero;
        this.sinopsis = sinopsis;
        this.valoracion = valoracion;
        this.imagenUrl = imagenUrl;
    }

    public int getId() {
        return id; 
    }
    public void setId(int id) {
        this.id = id; 
    }

    public String getTitulo() {
        return titulo; 
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo; 
    }

    public String getTipo() {
        return tipo; 
    }
    public void setTipo(String tipo) {
        this.tipo = tipo; 
    }

    public String getGenero() {
        return genero; 
    }
    public void setGenero(String genero) {
        this.genero = genero; 
    }

    public String getSinopsis() {
        return sinopsis; 
    }
    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis; 
    }

    public double getValoracion() {
        return valoracion; 
    }
    public void setValoracion(double valoracion) {
        this.valoracion = valoracion; 
    }

    public String getImagenUrl() {
        return imagenUrl; 
    }
    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl; 
    }

    @Override
    public String toString() {
        return "Contenido{id=" + id + ", titulo=" + titulo + ", tipo=" + tipo
                + ", valoracion=" + valoracion + "}";
    }
}
