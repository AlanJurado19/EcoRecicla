package negocio;

import modelo.Contenedor;
import modelo.TipoMaterial;
import java.util.ArrayList;

// Modulo: Gestion de Contenedores.
// Contiene el CRUD de contenedores (RF1, RF3, RF4) y el calculo
// de capacidad restante / alerta de llenado (RF2).
public class GestorContenedores {
    private ArrayList<Contenedor> contenedores;
    private int contadorId;

    public GestorContenedores() {
        contenedores = new ArrayList<>();
        contadorId = 1;
    }

    // RF1: Registrar contenedor
    public Contenedor registrar(String ubicacion, TipoMaterial tipoMaterial, double capacidadMaximaKg) {
        Contenedor c = new Contenedor(contadorId, ubicacion, tipoMaterial, capacidadMaximaKg);
        contenedores.add(c);
        contadorId++;
        return c;
    }

    public ArrayList<Contenedor> listar() {
        return contenedores;
    }

    public Contenedor buscarPorId(int id) {
        for (Contenedor c : contenedores) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    // RF3: Actualizar contenedor
    public boolean actualizar(int id, String ubicacion, double capacidadMaximaKg) {
        Contenedor c = buscarPorId(id);
        if (c == null) {
            return false;
        }
        c.setUbicacion(ubicacion);
        c.setCapacidadMaximaKg(capacidadMaximaKg);
        return true;
    }

    // RF4: Eliminar contenedor
    public boolean eliminar(int id) {
        Contenedor c = buscarPorId(id);
        if (c == null) {
            return false;
        }
        contenedores.remove(c);
        return true;
    }

    // RF2: Calcular cuantos contenedores estan cerca de llenarse (>= 80%)
    public ArrayList<Contenedor> listarContenedoresCriticos() {
        ArrayList<Contenedor> criticos = new ArrayList<>();
        for (Contenedor c : contenedores) {
            if (c.estaCercaDeLlenarse()) {
                criticos.add(c);
            }
        }
        return criticos;
    }
}
