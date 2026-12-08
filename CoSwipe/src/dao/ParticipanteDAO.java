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
import modelo.Participante;

public class ParticipanteDAO {

    private List<Participante> participantes = new ArrayList<>();
    private int siguienteId = 1;

    /** Guarda el participante y le asigna un id. Devuelve el id. */
    public int insertar(Participante p) {
        p.setId(siguienteId);
        siguienteId++;
        participantes.add(p);
        return p.getId();
    }

    /** Devuelve el participante con ese id, o null. */
    public Participante buscarPorId(int id) {
        for (int i = 0; i < participantes.size(); i++) {
            if (participantes.get(i).getId() == id) {
                return participantes.get(i);
            }
        }
        return null;
    }

    public List<Participante> listar() {
        return new ArrayList<>(participantes);
    }

    /** Participantes de una sala. */
    public List<Participante> listarPorSala(String pinSala) {
        List<Participante> resultado = new ArrayList<>();
        for (int i = 0; i < participantes.size(); i++) {
            if (participantes.get(i).getPinSala().equals(pinSala)) {
                resultado.add(participantes.get(i));
            }
        }
        return resultado;
    }

    /** Cuántos hay en una sala. */
    public int contarPorSala(String pinSala) {
        int total = 0;
        for (int i = 0; i < participantes.size(); i++) {
            if (participantes.get(i).getPinSala().equals(pinSala)) {
                total++;
            }
        }
        return total;
    }

    public boolean actualizar(Participante p) {
        for (int i = 0; i < participantes.size(); i++) {
            if (participantes.get(i).getId() == p.getId()) {
                participantes.set(i, p);
                return true;
            }
        }
        return false;
    }

    public boolean eliminar(int id) {
        for (int i = 0; i < participantes.size(); i++) {
            if (participantes.get(i).getId() == id) {
                participantes.remove(i);
                return true;
            }
        }
        return false;
    }
}
