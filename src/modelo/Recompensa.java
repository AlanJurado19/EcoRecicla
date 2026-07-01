package modelo;

// Clase que representa un premio que se puede canjear con puntos.
public class Recompensa {
    private int id;
    private String nombre;
    private String descripcion;
    private double puntosRequeridos;
    private int stock;

    public Recompensa(int id, String nombre, String descripcion, double puntosRequeridos, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.puntosRequeridos = puntosRequeridos;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPuntosRequeridos() {
        return puntosRequeridos;
    }

    public void setPuntosRequeridos(double puntosRequeridos) {
        this.puntosRequeridos = puntosRequeridos;
    }

    public int getStock() {
        return stock;
    }

    public void reducirStock() {
        this.stock--;
    }

    public boolean hayStock() {
        return stock > 0;
    }

    @Override
    public String toString() {
        return id + " - " + nombre + " (" + puntosRequeridos + " pts, stock: " + stock + ")";
    }
}
