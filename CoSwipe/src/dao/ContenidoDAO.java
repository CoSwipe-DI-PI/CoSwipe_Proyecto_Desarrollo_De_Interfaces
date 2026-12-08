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
import modelo.Contenido;

public class ContenidoDAO {

    private List<Contenido> contenidos = new ArrayList<>();
    private int siguienteId = 1;

    public int insertar(Contenido c) {
        c.setId(siguienteId);
        siguienteId++;
        contenidos.add(c);
        return c.getId();
    }

    public Contenido buscarPorId(int id) {
        for (int i = 0; i < contenidos.size(); i++) {
            if (contenidos.get(i).getId() == id) {
                return contenidos.get(i);
            }
        }
        return null;
    }

    public List<Contenido> listar() {
        return new ArrayList<>(contenidos);
    }

    /** "Pelicula", "Serie" o "Videojuego". */
    public List<Contenido> listarPorTipo(String tipo) {
        List<Contenido> resultado = new ArrayList<>();
        for (int i = 0; i < contenidos.size(); i++) {
            if (contenidos.get(i).getTipo().equals(tipo)) {
                resultado.add(contenidos.get(i));
            }
        }
        return resultado;
    }

    public boolean actualizar(Contenido c) {
        for (int i = 0; i < contenidos.size(); i++) {
            if (contenidos.get(i).getId() == c.getId()) {
                contenidos.set(i, c);
                return true;
            }
        }
        return false;
    }

    public boolean eliminar(int id) {
        for (int i = 0; i < contenidos.size(); i++) {
            if (contenidos.get(i).getId() == id) {
                contenidos.remove(i);
                return true;
            }
        }
        return false;
    }
}
