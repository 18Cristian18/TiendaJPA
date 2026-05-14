package com.mycompany.tiendajpa;

import modelo.Categoria;
import modelo.Cliente;
import modelo.Pedido;
import modelo.Proveedor;
import modelo.Videojuego;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class App {

    public static void main(String[] args) {
        
        EntityManagerFactory emf =
        Persistence.createEntityManagerFactory("TiendaPU");

EntityManager em = emf.createEntityManager();

System.out.println("Conexion exitosa con la base de datos");
        
        
        Cliente cliente = new Cliente(
                1,
                "Cristian",
                "cristian@gmail.com",
                "0999999999"
        );

        Pedido pedido = new Pedido(
                1,
                "14/05/2026",
                120.50,
                "Pagado"
        );

        Videojuego videojuego = new Videojuego(
                1,
                "FIFA 26",
                69.99,
                15
        );

        Categoria categoria = new Categoria(
                1,
                "Deportes"
        );

        Proveedor proveedor = new Proveedor(
                1,
                "Carlos Perez",
                "GameStore"
        );

        System.out.println("===== SISTEMA DE VIDEOJUEGOS =====");

        System.out.println("\nCLIENTE");
        System.out.println(cliente.getNombre());

        System.out.println("\nPEDIDO");
        System.out.println(pedido.getEstado());

        System.out.println("\nVIDEOJUEGO");
        System.out.println(videojuego.getNombre());

        System.out.println("\nCATEGORIA");
        System.out.println(categoria.getNombre());

        System.out.println("\nPROVEEDOR");
        System.out.println(proveedor.getEmpresa());
    }
}