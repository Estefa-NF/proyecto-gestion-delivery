package colas;

import dinamico.Pedido;

public class ColaPrioridad {
    private class NodoPrioridad {
        Pedido pedido;
        int prioridad;
        NodoPrioridad siguiente;

        NodoPrioridad(Pedido pedido, int prioridad) {
            this.pedido = pedido;
            this.prioridad = prioridad;
            this.siguiente = null;
        }
    }

    private NodoPrioridad frente;

    public ColaPrioridad() {
        this.frente = null;
    }

    public boolean isEmpty() {
        return frente == null;
    }

    public void enqueue(Pedido pedido, int prioridad) {
        NodoPrioridad nuevo = new NodoPrioridad(pedido, prioridad);

        if (frente == null || prioridad > frente.prioridad) {
            nuevo.siguiente = frente;
            frente = nuevo;
        } else {
            NodoPrioridad actual = frente;
            while (actual.siguiente != null && actual.siguiente.prioridad >= prioridad) {
                actual = actual.siguiente;
            }
            nuevo.siguiente = actual.siguiente;
            actual.siguiente = nuevo;
        }
        System.out.println(" ENQUEUE (Prioridad " + prioridad + "): Pedido #" + pedido.getIdPedido() + " (" + pedido.getNombreRestaurante() + ")");
    }

    public Pedido dequeue() {
        if (isEmpty()) {
            System.out.println("COLA PRIORIDAD VACÍA.");
            return null;
        }
        Pedido despachado = frente.pedido;
        int prio = frente.prioridad;
        frente = frente.siguiente;
        System.out.println("🚀 DEQUEUE (Prioridad " + prio + "): Despachando pedido #" + despachado.getIdPedido() + " (" + despachado.getNombreRestaurante() + ")");
        return despachado;
    }
}