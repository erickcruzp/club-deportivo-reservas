package pe.edu.iesptecnojuliaca.clubdeportivo.model;

public class Cancha {
    private String nombre;
    private String deporte; // Futbol, Basquet, Voley
    private String tipo;    // Grass, Loza, Arena
    private double tarifaHora;

    public Cancha(String nombre, String deporte, String tipo, double tarifaHora) {
        this.nombre = nombre;
        this.deporte = deporte;
        this.tipo = tipo;
        this.tarifaHora = tarifaHora;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDeporte() {
        return deporte;
    }

    public String getTipo() {
        return tipo;
    }

    public double getTarifaHora() {
        return tarifaHora;
    }
}
