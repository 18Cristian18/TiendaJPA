package modelo;

public class Main {

    public static void main(String[] args) {

        Cliente c1 = new Cliente(1, "Cristian", "cristian@gmail.com");
        Pedido p1 = new Pedido(1, "30/04/2026", 150.75);

        System.out.println("Cliente registrado");
        System.out.println("Pedido registrado");
    }
}