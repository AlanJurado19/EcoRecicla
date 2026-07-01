package negocio;

// Excepcion propia: se lanza cuando un reciclador no tiene puntos
// suficientes para canjear, o cuando la recompensa no tiene stock.
public class SaldoInsuficienteException extends Exception {
    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}
