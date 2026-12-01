package arboles;

import dinamico.Pedido;

public class NodoArbol {
    public Pedido pedido;
    public NodoArbol izquierdo;
    public NodoArbol derecho;

    public NodoArbol(Pedido pedido) {
        this.pedido = pedido;
        this.izquierdo = null;
        this.derecho = null;
    }
}