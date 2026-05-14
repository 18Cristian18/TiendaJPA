package modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Videojuego {

    @Id
    private int idVideojuego;

    private String nombre;
    private double precio;
    private int stock;
    @ManyToOne
private Categoria categoria;
    @ManyToOne
private Proveedor proveedor;

    public Videojuego() {
    }

    public Videojuego(int idVideojuego, String nombre, double precio, int stock) {
        this.idVideojuego = idVideojuego;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public int getIdVideojuego() {
        return idVideojuego;
    }

    public void setIdVideojuego(int idVideojuego) {
        this.idVideojuego = idVideojuego;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}