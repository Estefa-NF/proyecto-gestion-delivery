package listas;

import dinamico.NodoPedido;
import dinamico.Pedido;

public class RutaCircular {
    private NodoPedido head;
    private NodoPedido tail;

    public RutaCircular() {
        this.head = null;
        this.tail = null;
    }

    public void insertar(Pedido pedido) {
        NodoPedido nuevo = new NodoPedido(pedido);
        if (head == null) {
            head = nuevo;
            tail = nuevo;
            tail.setSiguiente(head);
        } else {
            tail.setSiguiente(nuevo);
            tail = nuevo;
            tail.setSiguiente(head);
        }
        System.out.println("🔁 CIRCULAR: Pedido #" + pedido.getIdPedido() + " agregado al ciclo.");
    }

    public void eliminarPorId(int idBuscado) {
        if (head == null) {
            System.out.println("La lista circular está vacía.");
            return;
        }

        NodoPedido actual = head;
        NodoPedido anterior = tail;

        do {
            if (actual.getPedidoActual().getIdPedido() == idBuscado) {
                if (head == tail) {
                    head = null;
                    tail = null;
                } else if (actual == head) {
                    head = head.getSiguiente();
                    tail.setSiguiente(head);
                } else if (actual == tail) {
                    tail = anterior;
                    tail.setSiguiente(head);
                } else {
                    anterior.setSiguiente(actual.getSiguiente());
                }
                System.out.println("Eliminado: Pedido #" + idBuscado + " retirado del ciclo.");
                return;
            }
            anterior = actual;
            actual = actual.getSiguiente();
        } while (actual != head);

        System.out.println("Pedido #" + idBuscado + " no encontrado en el ciclo.");
    }

    public void mostrarCiclo() {
        if (head == null) {
            System.out.println("CICLO: Vacío.");
            return;
        }
        System.out.print("CICLO:");
        NodoPedido actual = head;
        do {
            System.out.print("[" + actual.getPedidoActual().getNombreRestaurante() + "]");
            actual = actual.getSiguiente();
        } while (actual != head);
        System.out.println("(vuelve a " + head.getPedidoActual().getNombreRestaurante() + ")");
    }
}
