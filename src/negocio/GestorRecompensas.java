package negocio;

import modelo.Recompensa;
import java.util.ArrayList;

// Modulo: Gestion de Recompensas.
// CRUD de recompensas disponibles para canje.
public class GestorRecompensas {
    private ArrayList<Recompensa> recompensas;
    private int contadorId;

    public GestorRecompensas() {
        recompensas = new ArrayList<>();
        contadorId = 1;
    }

    // RF1: Registrar recompensa
    public Recompensa registrar(String nombre, String descripcion, double puntosRequeridos, int stock) {
        Recompensa r = new Recompensa(contadorId, nombre, descripcion, puntosRequeridos, stock);
        recompensas.add(r);
        contadorId++;
        return r;
    }

    // RF3: Consultar recompensas disponibles
    public ArrayList<Recompensa> listar() {
        return recompensas;
    }

    public Recompensa buscarPorId(int id) {
        for (Recompensa r : recompensas) {
            if (r.getId() == id) {
                return r;
            }
        }
        return null;
    }

    public boolean actualizar(int id, String nombre, String descripcion, double puntosRequeridos) {
        Recompensa r = buscarPorId(id);
        if (r == null) {
            return false;
        }
        r.setNombre(nombre);
        r.setDescripcion(descripcion);
        r.setPuntosRequeridos(puntosRequeridos);
        return true;
    }

    // RF4: Eliminar recompensa
    public boolean eliminar(int id) {
        Recompensa r = buscarPorId(id);
        if (r == null) {
            return false;
        }
        recompensas.remove(r);
        return true;
    }
}
