package modelo;

public class Pedido {

    private int id;
    private String fecha;
    private double total;

    public Pedido() {
    }

    public Pedido(int id, String fecha, double total) {
        this.id = id;
        this.fecha = fecha;
        this.total = total;
    }
}