package colas;

import dinamico.Pedido;

public class MainColasAvanzadas {
    public static void main(String[] args) {
        System.out.println("-1. PRUEBA COLA CIRCULAR CON ARREGLO-");
        ColaCircularArreglo barra = new ColaCircularArreglo(2);
        barra.enqueue(new Pedido(1, "KFC"));
        barra.enqueue(new Pedido(2, "Popeyes"));
        barra.enqueue(new Pedido(3, "Bembos"));
        barra.dequeue();
        barra.enqueue(new Pedido(3, "Bembos"));

        System.out.println("\n--- 2. PRUEBA COLA CON PRIORIDAD (1=Normal, 2=Express, 3=VIP) ---");
        ColaPrioridad despachoVIP = new ColaPrioridad();
        despachoVIP.enqueue(new Pedido(10, "Pollo a la Brasa"), 1);
        despachoVIP.enqueue(new Pedido(11, "Sushi VIP"), 3);
        despachoVIP.enqueue(new Pedido(12, "Hamburguesa Express"), 2);

        System.out.println("\n[DESPACHANDO POR PRIORIDAD]");
        despachoVIP.dequeue();
        despachoVIP.dequeue();
        despachoVIP.dequeue();
    }
}