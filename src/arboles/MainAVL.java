package arboles;

import dinamico.Pedido;

public class MainAVL {
    public static void main(String[] args) {
        ArbolAVL avl = new ArbolAVL();

        avl.insertar(new Pedido(30, "Av. Ejército - En camino"));
        avl.insertar(new Pedido(20, "Calle Mercaderes - Pendiente"));
        avl.insertar(new Pedido(10, "Av. Porongoche - Entregado"));
        avl.insertar(new Pedido(25, "Urb. Lambramani - En camino"));
        avl.insertar(new Pedido(40, "Miraflores - Pendiente"));
        avl.insertar(new Pedido(50, "Cayma - Entregado"));

        System.out.println("=== Recorrido InOrden AVL (ordenado + Factor de Balance) ===");
        avl.mostrarInOrden();

        System.out.println("\n=== Eliminar ID 20 y verificar balance ===");
        avl.eliminar(20);
        avl.mostrarInOrden();
    }
}