/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Felipe Jimenez
 */
public class Usuario {

    // POJO
    private int id;
    private String nick;
    private String contrasenaHash; // nunca la contraseña completa, solo su resumen

    public Usuario() {
    }

    public Usuario(int id, String nick, String contrasenaHash) {
        this.id = id;                 
        this.nick = nick;
        this.contrasenaHash = contrasenaHash;
    }

    public int getId() {
        return id; 
    }
    public void setId(int id) {
        this.id = id; 
    }

    public String getNick() {
        return nick; 
    }
    public void setNick(String nick) {
        this.nick = nick; 
    }

    public String getContrasenaHash() {
        return contrasenaHash; 
    }
    public void setContrasenaHash(String contrasenaHash) {
        this.contrasenaHash = contrasenaHash; 
    }

    @Override
    public String toString() {
        return "Usuario{id=" + id + ", nick=" + nick + "}";
    }
}