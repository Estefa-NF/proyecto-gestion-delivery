package listas;

import dinamico.Pedido;

public class RutaDoble {
    private NodoDoble inicio;
    private NodoDoble fin;

    public RutaDoble() {
        this.inicio = null;
        this.fin = null;
    }

    public void insertarInicio(Pedido pedido) {
        NodoDoble nuevo = new NodoDoble(pedido);
        if (inicio == null) {
            inicio = nuevo;
            fin = nuevo;
        } else {
            nuevo.setSiguiente(inicio);
            inicio.setAnterior(nuevo);
            inicio = nuevo;
        }
        System.out.println("⬅️ INICIO: Pedido #" + pedido.getIdPedido() + " agregado al inicio.");
    }

    public void insertarFinal(Pedido pedido) {
        NodoDoble nuevo = new NodoDoble(pedido);
        if (inicio == null) {
            inicio = nuevo;
            fin = nuevo;
        } else {
            fin.setSiguiente(nuevo);
            nuevo.setAnterior(fin);
            fin = nuevo;
        }
        System.out.println("➡️ FINAL: Pedido #" + pedido.getIdPedido() + " agregado al final.");
    }

    public void eliminarPorId(int idBuscado) {
        NodoDoble actual = inicio;

        while (actual != null) {
            if (actual.getPedido().getIdPedido() == idBuscado) {
                if (actual == inicio && actual == fin) {
                    inicio = null;
                    fin = null;
                } else if (actual == inicio) {
                    inicio = actual.getSiguiente();
                    inicio.setAnterior(null);
                } else if (actual == fin) {
                    fin = actual.getAnterior();
                    fin.setSiguiente(null);
                } else {
                    actual.getAnterior().setSiguiente(actual.getSiguiente());
                    actual.getSiguiente().setAnterior(actual.getAnterior());
                }
                System.out.println("❌ ELIMINADO: Pedido #" + idBuscado + " borrado de la ruta doble.");
                return;
            }
            actual = actual.getSiguiente();
        }
        System.out.println("⚠️ Pedido #" + idBuscado + " no encontrado.");
    }

    public void recorrerAdelante() {
        System.out.print("⏩ IDA: null <- ");
        NodoDoble actual = inicio;
        while (actual != null) {
            System.out.print("[" + actual.getPedido().getNombreRestaurante() + "] <-> ");
            actual = actual.getSiguiente();
        }
        System.out.println("null");
    }

    public void recorrerAtras() {
        System.out.print("⏪ VUELTA: null <- ");
        NodoDoble actual = fin;
        while (actual != null) {
            System.out.print("[" + actual.getPedido().getNombreRestaurante() + "] <-> ");
            actual = actual.getAnterior();
        }
        System.out.println("null");
    }
}