package negocio;

// Excepcion propia: se lanza cuando se intenta registrar una
// recoleccion con mas kg de los que el contenedor puede recibir.
public class CapacidadExcedidaException extends Exception {
    public CapacidadExcedidaException(String mensaje) {
        super(mensaje);
    }
}
