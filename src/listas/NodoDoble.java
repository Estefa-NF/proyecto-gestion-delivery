package listas;

import dinamico.Pedido;

public class NodoDoble {
    private Pedido pedido;
    private NodoDoble siguiente;
    private NodoDoble anterior;

    public NodoDoble(Pedido pedido) {
        this.pedido = pedido;
        this.siguiente = null;
        this.anterior = null;
    }

    public Pedido getPedido() { return pedido; }
    public NodoDoble getSiguiente() { return siguiente; }
    public void setSiguiente(NodoDoble siguiente) { this.siguiente = siguiente; }
    public NodoDoble getAnterior() { return anterior; }
    public void setAnterior(NodoDoble anterior) { this.anterior = anterior; }
}