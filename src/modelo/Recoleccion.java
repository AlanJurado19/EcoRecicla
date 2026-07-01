package modelo;

import java.time.LocalDate;

// Clase que representa la entrega de material de un reciclador
// en un contenedor, y los puntos que genera esa entrega.
public class Recoleccion {
    private int id;
    private Reciclador reciclador;
    private Contenedor contenedor;
    private TipoMaterial tipoMaterial;
    private double kilogramos;
    private LocalDate fecha;
    private double puntosGenerados;

    public Recoleccion(int id, Reciclador reciclador, Contenedor contenedor,
                        TipoMaterial tipoMaterial, double kilogramos, LocalDate fecha) {
        this.id = id;
        this.reciclador = reciclador;
        this.contenedor = contenedor;
        this.tipoMaterial = tipoMaterial;
        this.kilogramos = kilogramos;
        this.fecha = fecha;
        this.puntosGenerados = calcularPuntos();
    }

    // Calcula los puntos generados: kilogramos multiplicados por
    // el valor en puntos por kilo del tipo de material entregado.
    private double calcularPuntos() {
        return kilogramos * tipoMaterial.getPuntosPorKilo();
    }

    public int getId() {
        return id;
    }

    public Reciclador getReciclador() {
        return reciclador;
    }

    public Contenedor getContenedor() {
        return contenedor;
    }

    public TipoMaterial getTipoMaterial() {
        return tipoMaterial;
    }

    public double getKilogramos() {
        return kilogramos;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public double getPuntosGenerados() {
        return puntosGenerados;
    }

    @Override
    public String toString() {
        return id + " - " + reciclador.getNombre() + " - " + kilogramos + "kg "
                + tipoMaterial + " (" + puntosGenerados + " pts)";
    }
}
