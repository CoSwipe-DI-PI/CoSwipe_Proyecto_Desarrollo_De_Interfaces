/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author felip
 */
import java.util.ArrayList;
import java.util.List;
import modelo.Usuario;

public class UsuarioDAO {

    private List<Usuario> usuarios = new ArrayList<>();
    private int siguienteId = 1;

    /** Devuelve false si el nick ya existe. */
    public boolean insertar(Usuario u) {
        if (buscarPorNick(u.getNick()) != null) {
            return false;
        }
        u.setId(siguienteId);
        siguienteId++;
        usuarios.add(u);
        return true;
    }

    public Usuario buscarPorNick(String nick) {
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getNick().equalsIgnoreCase(nick)) {
                return usuarios.get(i);
            }
        }
        return null;
    }

    public List<Usuario> listar() {
        return new ArrayList<>(usuarios);
    }

    public boolean actualizar(Usuario u) {
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getId() == u.getId()) {
                usuarios.set(i, u);
                return true;
            }
        }
        return false;
    }

    public boolean eliminar(int id) {
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getId() == id) {
                usuarios.remove(i);
                return true;
            }
        }
        return false;
    }
}
