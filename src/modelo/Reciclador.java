package modelo;

// Clase que representa a un reciclador (vecino registrado en el sistema).
public class Reciclador {
    private int id;
    private String nombre;
    private String cedula;
    private String email;
    private double puntosAcumulados;

    public Reciclador(int id, String nombre, String cedula, String email) {
        this.id = id;
        this.nombre = nombre;
        this.cedula = cedula;
        this.email = email;
        this.puntosAcumulados = 0;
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

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getPuntosAcumulados() {
        return puntosAcumulados;
    }

    public void sumarPuntos(double puntos) {
        this.puntosAcumulados += puntos;
    }

    public void restarPuntos(double puntos) {
        this.puntosAcumulados -= puntos;
    }

    @Override
    public String toString() {
        return id + " - " + nombre + " (" + puntosAcumulados + " pts)";
    }
}
