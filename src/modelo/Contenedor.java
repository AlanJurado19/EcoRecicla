package modelo;

// Clase que representa un contenedor de recoleccion ubicado
// en un punto del barrio o campus.
public class Contenedor {
    private int id;
    private String ubicacion;
    private TipoMaterial tipoMaterial;
    private double capacidadMaximaKg;
    private double cantidadActualKg;

    public Contenedor(int id, String ubicacion, TipoMaterial tipoMaterial, double capacidadMaximaKg) {
        this.id = id;
        this.ubicacion = ubicacion;
        this.tipoMaterial = tipoMaterial;
        this.capacidadMaximaKg = capacidadMaximaKg;
        this.cantidadActualKg = 0;
    }

    public int getId() {
        return id;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public TipoMaterial getTipoMaterial() {
        return tipoMaterial;
    }

    public void setTipoMaterial(TipoMaterial tipoMaterial) {
        this.tipoMaterial = tipoMaterial;
    }

    public double getCapacidadMaximaKg() {
        return capacidadMaximaKg;
    }

    public void setCapacidadMaximaKg(double capacidadMaximaKg) {
        this.capacidadMaximaKg = capacidadMaximaKg;
    }

    public double getCantidadActualKg() {
        return cantidadActualKg;
    }

    public void agregarCarga(double kg) {
        this.cantidadActualKg += kg;
    }

    // Calcula cuantos kg le quedan disponibles al contenedor
    public double getCapacidadRestante() {
        return capacidadMaximaKg - cantidadActualKg;
    }

    // Calcula el porcentaje de llenado actual
    public double getPorcentajeLlenado() {
        return (cantidadActualKg / capacidadMaximaKg) * 100;
    }

    // Indica si el contenedor ya supero el 80% de su capacidad
    public boolean estaCercaDeLlenarse() {
        return getPorcentajeLlenado() >= 80;
    }

    @Override
    public String toString() {
        return id + " - " + ubicacion + " (" + tipoMaterial + ")";
    }
}
