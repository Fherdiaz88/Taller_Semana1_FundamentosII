package modelo;

public class Cliente {
    private final String id;
    private String nombre;
    private boolean esVip;

    public Cliente(String id, String nombre, boolean esVip) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El ID del cliente es obligatorio.");
        }
        this.id = id;
        this.nombre = nombre;
        this.esVip = esVip;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public boolean isVip() { return esVip; }
    public void setVip(boolean esVip) { this.esVip = esVip; }
}