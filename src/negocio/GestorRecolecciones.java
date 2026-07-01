package negocio;

import modelo.Recoleccion;
import modelo.Reciclador;
import modelo.Contenedor;
import modelo.TipoMaterial;
import java.time.LocalDate;
import java.util.ArrayList;

// Modulo: Gestion de Recolecciones.
// RF1: registrar una recoleccion.
// RF2 (regla de negocio): valida que el contenedor tenga capacidad,
// calcula los puntos segun el material y actualiza el contenedor
// y el saldo de puntos del reciclador.
public class GestorRecolecciones {
    private ArrayList<Recoleccion> recolecciones;
    private int contadorId;

    public GestorRecolecciones() {
        recolecciones = new ArrayList<>();
        contadorId = 1;
    }

    // RF1 + RF2: Registrar recoleccion y calcular puntos
    public Recoleccion registrar(Reciclador reciclador, Contenedor contenedor,
                                  TipoMaterial tipoMaterial, double kilogramos)
            throws CapacidadExcedidaException {

        if (kilogramos <= 0) {
            throw new IllegalArgumentException("Los kilogramos deben ser mayores a cero");
        }
        if (kilogramos > contenedor.getCapacidadRestante()) {
            throw new CapacidadExcedidaException(
                    "El contenedor no tiene capacidad suficiente. Capacidad restante: "
                            + contenedor.getCapacidadRestante() + " kg");
        }

        Recoleccion r = new Recoleccion(contadorId, reciclador, contenedor, tipoMaterial, kilogramos, LocalDate.now());
        contenedor.agregarCarga(kilogramos);
        reciclador.sumarPuntos(r.getPuntosGenerados());
        recolecciones.add(r);
        contadorId++;
        return r;
    }

    public ArrayList<Recoleccion> listar() {
        return recolecciones;
    }

    // RF3: Consultar recolecciones de un reciclador especifico
    public ArrayList<Recoleccion> listarPorReciclador(Reciclador reciclador) {
        ArrayList<Recoleccion> resultado = new ArrayList<>();
        for (Recoleccion r : recolecciones) {
            if (r.getReciclador().getId() == reciclador.getId()) {
                resultado.add(r);
            }
        }
        return resultado;
    }

    // RF4: Eliminar un registro de recoleccion erroneo
    public boolean eliminar(int id) {
        Recoleccion aEliminar = null;
        for (Recoleccion r : recolecciones) {
            if (r.getId() == id) {
                aEliminar = r;
                break;
            }
        }
        if (aEliminar == null) {
            return false;
        }
        recolecciones.remove(aEliminar);
        return true;
    }
}
