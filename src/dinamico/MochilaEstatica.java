package dinamico;

public class MochilaEstatica {
    private Pedido[] pila;
    private int top;
    private int capacidad;

    public MochilaEstatica(int capacidad) {
        this.capacidad = capacidad;
        this.pila = new Pedido[capacidad];
        this.top = -1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == capacidad - 1;
    }

    public void push(Pedido pedido) {
        if (isFull()) {
            System.out.println("❌ DESBORDAMIENTO (Overflow): La mochila está llena, no cabe el pedido #" + pedido.getIdPedido());
        } else {
            top++;
            pila[top] = pedido;
            System.out.println("📦 PUSH (Estática): Pedido #" + pedido.getIdPedido() + " (" + pedido.getNombreRestaurante() + ") guardado en posición " + top);
        }
    }

    public Pedido pop() {
        if (isEmpty()) {
            System.out.println("⚠️ SUBDESBORDAMIENTO (Underflow): La mochila está vacía, nada que entregar.");
            return null;
        } else {
            Pedido entregado = pila[top];
            pila[top] = null;
            top--;
            System.out.println("🏍️ POP (Estática): Pedido #" + entregado.getIdPedido() + " entregado.");
            return entregado;
        }
    }

    public Pedido peek() {
        if (isEmpty()) {
            System.out.println("👀 PEEK: La mochila está vacía.");
            return null;
        }
        System.out.println("👀 PEEK: En la cima está el pedido #" + pila[top].getIdPedido() + " (" + pila[top].getNombreRestaurante() + ")");
        return pila[top];
    }
}