package arboles;

import dinamico.Pedido;

public class NodoAVL {
    public Pedido pedido;
    public int altura;
    public NodoAVL izquierdo;
    public NodoAVL derecho;

    public NodoAVL(Pedido pedido) {
        this.pedido = pedido;
        this.altura = 1;
        this.izquierdo = null;
        this.derecho = null;
    }
}