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
import modelo.Voto;

public class VotoDAO {

    private List<Voto> votos = new ArrayList<>();
    private int siguienteId = 1;

    public int insertar(Voto v) {
        v.setId(siguienteId);
        siguienteId++;
        votos.add(v);
        return v.getId();
    }

    public Voto buscarPorId(int id) {
        for (int i = 0; i < votos.size(); i++) {
            if (votos.get(i).getId() == id) {
                return votos.get(i);
            }
        }
        return null;
    }

    public List<Voto> listar() {
        return new ArrayList<>(votos);
    }

    /** Votos de una sala (datos del informe). */
    public List<Voto> listarPorSala(String pinSala) {
        List<Voto> resultado = new ArrayList<>();
        for (int i = 0; i < votos.size(); i++) {
            if (votos.get(i).getPinSala().equals(pinSala)) {
                resultado.add(votos.get(i));
            }
        }
        return resultado;
    }

    /** LIKE que tiene un título dentro de una sala. */
    public int contarLikes(String pinSala, String titulo) {
        int total = 0;
        for (int i = 0; i < votos.size(); i++) {
            Voto v = votos.get(i);
            if (v.getPinSala().equals(pinSala) && v.getTitulo().equals(titulo) && v.isLike()) {
                total++;
            }
        }
        return total;
    }

    public boolean actualizar(Voto v) {
        for (int i = 0; i < votos.size(); i++) {
            if (votos.get(i).getId() == v.getId()) {
                votos.set(i, v);
                return true;
            }
        }
        return false;
    }

    public boolean eliminar(int id) {
        for (int i = 0; i < votos.size(); i++) {
            if (votos.get(i).getId() == id) {
                votos.remove(i);
                return true;
            }
        }
        return false;
    }
}
