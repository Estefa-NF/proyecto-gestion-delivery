package listas;

import dinamico.Pedido;

public class MainDoble {
    public static void main(String[] args) {
        System.out.println("--- SEMANA 9: LISTA DOBLEMENTE ENLAZADA ---");
        RutaDoble ruta = new RutaDoble();

        ruta.insertarFinal(new Pedido(1, "KFC"));
        ruta.insertarFinal(new Pedido(2, "Popeyes"));
        ruta.insertarInicio(new Pedido(3, "McDonald's (VIP)"));

        System.out.println("\n[RECORRIDO BIDIRECCIONAL]");
        ruta.recorrerAdelante();
        ruta.recorrerAtras();

        System.out.println("\n[ELIMINANDO EL DEL MEDIO (ID 1 - KFC)]");
        ruta.eliminarPorId(1);
        ruta.recorrerAdelante();
        ruta.recorrerAtras();
    }
}