package dinamico;

public class MainPilaEstatica {
    public static void main(String[] args) {
        System.out.println("- PILA ESTÁTICA (CAPACIDAD MÁXIMA: 3) -");
        MochilaEstatica mochilaFija = new MochilaEstatica(3);

        mochilaFija.push(new Pedido(1, "KFC"));
        mochilaFija.push(new Pedido(2, "Bembos"));
        mochilaFija.push(new Pedido(3, "Pizza Hut"));

        mochilaFija.push(new Pedido(4, "Popeyes"));

        System.out.println("\n- REVISANDO CIMA Y ENTREGANDO (LIFO) -");
        mochilaFija.peek();
        mochilaFija.pop();
        mochilaFija.pop();
        mochilaFija.pop();
        mochilaFija.pop();
    }
}