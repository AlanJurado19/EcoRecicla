package negocio;

import modelo.Canje;
import modelo.Reciclador;
import modelo.Recompensa;
import java.time.LocalDate;
import java.util.ArrayList;

// Modulo: Gestion de Canjes.
// RF2 (regla de negocio): valida que el reciclador tenga puntos
// suficientes y que la recompensa tenga stock antes de autorizar
// el canje; luego descuenta puntos y reduce el stock.
public class GestorCanjes {
    private ArrayList<Canje> canjes;
    private int contadorId;

    public GestorCanjes() {
        canjes = new ArrayList<>();
        contadorId = 1;
    }

    // RF2: Realizar canje (regla de negocio principal del modulo)
    public Canje realizarCanje(Reciclador reciclador, Recompensa recompensa)
            throws SaldoInsuficienteException {

        if (!recompensa.hayStock()) {
            throw new SaldoInsuficienteException(
                    "La recompensa \"" + recompensa.getNombre() + "\" no tiene stock disponible");
        }
        if (reciclador.getPuntosAcumulados() < recompensa.getPuntosRequeridos()) {
            throw new SaldoInsuficienteException(
                    "Puntos insuficientes. El reciclador tiene " + reciclador.getPuntosAcumulados()
                            + " pts y se requieren " + recompensa.getPuntosRequeridos() + " pts");
        }

        Canje c = new Canje(contadorId, reciclador, recompensa, LocalDate.now());
        reciclador.restarPuntos(recompensa.getPuntosRequeridos());
        recompensa.reducirStock();
        canjes.add(c);
        contadorId++;
        return c;
    }

    // RF1: Consultar historial de canjes
    public ArrayList<Canje> listar() {
        return canjes;
    }
}
