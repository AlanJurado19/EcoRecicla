package modelo;

// Enum con los tipos de material reciclable y sus puntos por kilo.
public enum TipoMaterial {
    VIDRIO(5.0),
    PAPEL(3.0),
    PLASTICO(4.0),
    METAL(8.0);

    private final double puntosPorKilo;

    TipoMaterial(double puntosPorKilo) {
        this.puntosPorKilo = puntosPorKilo;
    }

    public double getPuntosPorKilo() {
        return puntosPorKilo;
    }
}
