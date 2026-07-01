package modelo;

import java.time.LocalDate;

// Clase que representa el canje de puntos por una recompensa.
public class Canje {
    private int id;
    private Reciclador reciclador;
    private Recompensa recompensa;
    private LocalDate fecha;
    private double puntosUtilizados;

    public Canje(int id, Reciclador reciclador, Recompensa recompensa, LocalDate fecha) {
        this.id = id;
        this.reciclador = reciclador;
        this.recompensa = recompensa;
        this.fecha = fecha;
        this.puntosUtilizados = recompensa.getPuntosRequeridos();
    }

    public int getId() {
        return id;
    }

    public Reciclador getReciclador() {
        return reciclador;
    }

    public Recompensa getRecompensa() {
        return recompensa;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public double getPuntosUtilizados() {
        return puntosUtilizados;
    }

    @Override
    public String toString() {
        return id + " - " + reciclador.getNombre() + " canjeo " + recompensa.getNombre();
    }
}
