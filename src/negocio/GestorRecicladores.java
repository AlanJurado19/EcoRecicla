package negocio;

import modelo.Reciclador;
import java.util.ArrayList;

// Modulo: Gestion de Recicladores.
// Contiene el CRUD de recicladores (RF1, RF3, RF4) y la consulta
// de su historial de puntos (RF2).
public class GestorRecicladores {
    private ArrayList<Reciclador> recicladores;
    private int contadorId;

    public GestorRecicladores() {
        recicladores = new ArrayList<>();
        contadorId = 1;
    }

    // RF1: Registrar reciclador
    public Reciclador registrar(String nombre, String cedula, String email) {
        Reciclador r = new Reciclador(contadorId, nombre, cedula, email);
        recicladores.add(r);
        contadorId++;
        return r;
    }

    public ArrayList<Reciclador> listar() {
        return recicladores;
    }

    public Reciclador buscarPorId(int id) {
        for (Reciclador r : recicladores) {
            if (r.getId() == id) {
                return r;
            }
        }
        return null;
    }

    // RF3: Actualizar datos de reciclador
    public boolean actualizar(int id, String nombre, String cedula, String email) {
        Reciclador r = buscarPorId(id);
        if (r == null) {
            return false;
        }
        r.setNombre(nombre);
        r.setCedula(cedula);
        r.setEmail(email);
        return true;
    }

    // RF4: Eliminar reciclador
    public boolean eliminar(int id) {
        Reciclador r = buscarPorId(id);
        if (r == null) {
            return false;
        }
        recicladores.remove(r);
        return true;
    }
}
