package listas;

import dinamico.Pedido;

public class MainRuta {
    public static void main(String[] args) {
        System.out.println("--- PRUEBAS SEMANA 8: BÚSQUEDA, ORDENAMIENTO E INVERSIÓN ---");

        RutaReparto ruta = new RutaReparto();
        ruta.insertarFinal(new Pedido(30, "Starbucks"));
        ruta.insertarFinal(new Pedido(10, "Burger King"));
        ruta.insertarFinal(new Pedido(20, "KFC"));

        System.out.println("\n[RUTA ORIGINAL]");
        ruta.mostrarRuta();


        System.out.println("\n[BÚSQUEDA]");
        ruta.buscarPorId(20);
        ruta.buscarPorId(99);

        System.out.println("\n[ORDENAMIENTO]");
        ruta.ordenarPorId();
        ruta.mostrarRuta();

        System.out.println("\n[INVERSIÓN DE RUTA]");
        ruta.invertirRuta();
        ruta.mostrarRuta();
    }
}