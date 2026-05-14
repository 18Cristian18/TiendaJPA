package modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.List;

@Entity
public class Proveedor {

    @Id
    private int idProveedor;

    private String nombre;
    private String empresa;
    @OneToMany
private List<Videojuego> videojuegos;

    public Proveedor() {
    }

    public Proveedor(int idProveedor, String nombre, String empresa) {
        this.idProveedor = idProveedor;
        this.nombre = nombre;
        this.empresa = empresa;
    }

    public int getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(int idProveedor) {
        this.idProveedor = idProveedor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }
}