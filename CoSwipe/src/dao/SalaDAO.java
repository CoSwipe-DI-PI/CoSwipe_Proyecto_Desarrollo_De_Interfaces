/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author Felipe Jimenez
 */
import java.util.ArrayList;
import java.util.List;
import modelo.Sala;

public class SalaDAO {

    private List<Sala> salas = new ArrayList<>();

    /** Guarda una sala. Devuelve false si ya existe una con ese PIN. */
    public boolean insertar(Sala sala) {
        if (sala == null || buscarPorPin(sala.getPin()) != null) {
            return false;
        }
        salas.add(sala);
        return true;
    }

    /** Devuelve la sala con ese PIN, o null si no existe. */
    public Sala buscarPorPin(String pin) {
        for (int i = 0; i < salas.size(); i++) {
            Sala s = salas.get(i);
            if (s.getPin().equals(pin)) {
                return s;
            }
        }
        return null;
    }

    /** Devuelve todas las salas. */
    public List<Sala> listar() {
        return new ArrayList<>(salas);
    }

    /** Devuelve solo las salas activas. */
    public List<Sala> listarActivas() {
        List<Sala> resultado = new ArrayList<>();
        for (int i = 0; i < salas.size(); i++) {
            if (salas.get(i).isActiva()) {
                resultado.add(salas.get(i));
            }
        }
        return resultado;
    }

    /** Sustituye la sala que tenga el mismo PIN. */
    public boolean actualizar(Sala sala) {
        for (int i = 0; i < salas.size(); i++) {
            if (salas.get(i).getPin().equals(sala.getPin())) {
                salas.set(i, sala);
                return true;
            }
        }
        return false;
    }

    /** Borra la sala con ese PIN. */
    public boolean eliminar(String pin) {
        for (int i = 0; i < salas.size(); i++) {
            if (salas.get(i).getPin().equals(pin)) {
                salas.remove(i);
                return true;
            }
        }
        return false;
    }
}
