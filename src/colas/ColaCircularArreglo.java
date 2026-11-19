package colas;

import dinamico.Pedido;

public class ColaCircularArreglo {
    private Pedido[] cola;
    private int frente;
    private int fin;
    private int tamano;

    public ColaCircularArreglo(int capacidad) {
        this.tamano = capacidad + 1;
        this.cola = new Pedido[this.tamano];
        this.frente = 0;
        this.fin = 0;
    }

    public boolean isEmpty() {
        return frente == fin;
    }

    public boolean isFull() {
        return (fin + 1) % tamano == frente;
    }

    public void enqueue(Pedido pedido) {
        if (isFull()) {
            System.out.println("COLA LLENA: No hay espacio en barra para el pedido #" + pedido.getIdPedido());
        } else {
            cola[fin] = pedido;
            fin = (fin + 1) % tamano;
            System.out.println("Pedido #" + pedido.getIdPedido() + " (" + pedido.getNombreRestaurante() + ") en barra.");
        }
    }

    public Pedido dequeue() {
        if (isEmpty()) {
            System.out.println(" Cola vacia: No hay pedidos para despachar.");
            return null;
        } else {
            Pedido despachado = cola[frente];
            cola[frente] = null;
            frente = (frente + 1) % tamano;
            System.out.println("DEQUEUE: Pedido #" + despachado.getIdPedido() + " despachado.");
            return despachado;
        }
    }
}