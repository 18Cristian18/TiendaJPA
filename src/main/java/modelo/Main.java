package modelo;

public class Main {

    public static void main(String[] args) {

        // Cliente
        Cliente cliente = new Cliente(
                1,
                "Cristian",
                "cristian@gmail.com",
                "0999999999"
        );

        // Pedido
        Pedido pedido = new Pedido(
                1,
                "14/05/2026",
                120.50,
                "Pagado"
        );

        // Videojuego
        Videojuego videojuego = new Videojuego(
                1,
                "FIFA 26",
                69.99,
                15
        );

        // Categoria
        Categoria categoria = new Categoria(
                1,
                "Deportes"
        );

        // Proveedor
        Proveedor proveedor = new Proveedor(
                1,
                "Carlos Perez",
                "GameStore"
        );

        System.out.println("===== SISTEMA DE VIDEOJUEGOS =====");

        System.out.println("\nCLIENTE");
        System.out.println(cliente.getNombre());
        System.out.println(cliente.getCorreo());

        System.out.println("\nPEDIDO");
        System.out.println(pedido.getFecha());
        System.out.println(pedido.getEstado());

        System.out.println("\nVIDEOJUEGO");
        System.out.println(videojuego.getNombre());
        System.out.println(videojuego.getPrecio());

        System.out.println("\nCATEGORIA");
        System.out.println(categoria.getNombre());

        System.out.println("\nPROVEEDOR");
        System.out.println(proveedor.getEmpresa());

    }
}