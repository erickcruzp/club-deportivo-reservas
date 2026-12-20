package pe.edu.iesptecnojuliaca.clubdeportivo.model;

public class Deportista {

    private Long id;
    private String nombre;
    private String deporteFavorito; // Futbol, Basquet, Voley
    private boolean activo;

    public Deportista() {
    }

    public Deportista(Long id, String nombre, String deporteFavorito, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.deporteFavorito = deporteFavorito;
        this.activo = activo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDeporteFavorito() {
        return deporteFavorito;
    }

    public void setDeporteFavorito(String deporteFavorito) {
        this.deporteFavorito = deporteFavorito;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
