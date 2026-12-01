package listas;

import dinamico.NodoPedido;
import dinamico.Pedido;
public class RutaReparto {
    private NodoPedido head;
    public RutaReparto() {
        this.head = null;
    }
    public void insertarInicio(Pedido nuevoPedido) {
        NodoPedido nuevoNodo = new NodoPedido(nuevoPedido);
        nuevoNodo.setSiguiente(head);
        head = nuevoNodo;
        System.out.println(" URGENTE: Pedido #" + nuevoPedido.getIdPedido() + " insertado al inicio de la ruta.");
    }
    public void insertarFinal(Pedido nuevoPedido) {
        NodoPedido nuevoNodo = new NodoPedido(nuevoPedido);

        if (head == null) {
            head = nuevoNodo;
        } else {
            NodoPedido actual = head;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevoNodo);
        }
        System.out.println(" RUTA: Pedido #" + nuevoPedido.getIdPedido() + " agregado al final del recorrido.");
    }

    public void eliminarPorId(int idBuscado) {
        NodoPedido actual = head;
        NodoPedido anterior = null;

        while (actual != null) {
            if (actual.getPedidoActual().getIdPedido() == idBuscado) {
                if (anterior == null) {

                    head = actual.getSiguiente();
                } else {

                    anterior.setSiguiente(actual.getSiguiente());
                }
                System.out.println("CANCELADO: Pedido #" + idBuscado + " eliminado de la ruta.");
                return;
            }
            anterior = actual;
            actual = actual.getSiguiente();
        }
        System.out.println("ERROR: El pedido #" + idBuscado + " no se encontró en la ruta.");
    }
    public boolean buscarPorId(int idBuscado) {
        NodoPedido actual = head;
        while (actual != null) {
            if (actual.getPedidoActual().getIdPedido() == idBuscado) {
                System.out.println("🔍 ENCONTRADO: Pedido #" + idBuscado + " (" + actual.getPedidoActual().getNombreRestaurante() + ") está en la ruta.");
                return true;
            }
            actual = actual.getSiguiente();
        }
        System.out.println("🔍 NO ENCONTRADO: El pedido #" + idBuscado + " no está en esta ruta.");
        return false;
    }

    public void ordenarPorId() {
        if (head == null) {
            return;
        }
        boolean cambiado = true;
        while (cambiado) {
            NodoPedido actual = head;
            cambiado = false;
            while (actual.getSiguiente() != null) {
                if (actual.getPedidoActual().getIdPedido() > actual.getSiguiente().getPedidoActual().getIdPedido()) {
                    Pedido temp = actual.getPedidoActual();
                    actual.setPedidoActual(actual.getSiguiente().getPedidoActual());
                    actual.getSiguiente().setPedidoActual(temp);
                    cambiado = true;
                }
                actual = actual.getSiguiente();
            }
        }
        System.out.println("🔢 RUTA ORDENADA: Pedidos ordenados por ID (Burbuja).");
    }

    public void invertirRuta() {
        NodoPedido anterior = null;
        NodoPedido actual = head;
        NodoPedido siguiente = null;

        while (actual != null) {
            siguiente = actual.getSiguiente();
            actual.setSiguiente(anterior);
            anterior = actual;
            actual = siguiente;
        }
        head = anterior;
        System.out.println("🔄 RUTA INVERTIDA: Ahora empezarás por el último destino.");
    }

    public void mostrarRuta() {
        System.out.print(" MAPA DE RUTA:");
        NodoPedido actual = head;
        while (actual != null) {
            System.out.print("(" + actual.getPedidoActual().getNombreRestaurante() + ")");
            actual = actual.getSiguiente();
        }

        System.out.println("null");
    }
}