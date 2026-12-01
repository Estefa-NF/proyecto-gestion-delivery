package arboles;

import dinamico.Pedido;

public class MainArbol {
    public static void main(String[] args) {
        ArbolPedidos arbol = new ArbolPedidos();

        arbol.insertar(new Pedido(50, "Av. Ejército 401 - En camino"));
        arbol.insertar(new Pedido(25, "Calle Mercaderes 120 - Pendiente"));
        arbol.insertar(new Pedido(75, "Urb. Lambramani 305 - Entregado"));
        arbol.insertar(new Pedido(10, "Av. Porongoche 800 - Pendiente"));
        arbol.insertar(new Pedido(35, "Miraflores, Arequipa - En camino"));

        System.out.println("=== Recorrido InOrden (ordenado por ID) ===");
        arbol.mostrarInOrden();

        System.out.println("\n=== Recorrido PreOrden ===");
        arbol.mostrarPreOrden();

        System.out.println("\n=== Recorrido PostOrden ===");
        arbol.mostrarPostOrden();

        System.out.println("\n=== Buscar pedido ID 35 ===");
        Pedido buscado = arbol.buscar(35);
        System.out.println(buscado != null ? buscado : "Pedido no encontrado");

        System.out.println("\n=== Eliminar pedido ID 25 y ver InOrden ===");
        arbol.eliminar(25);
        arbol.mostrarInOrden();

        System.out.println("\n=== Altura del árbol ===");
        System.out.println("Altura: " + arbol.altura());

        System.out.println("\n=== Profundidad del pedido ID 35 ===");
        int prof = arbol.profundidad(35);
        System.out.println(prof >= 0 ? "Profundidad: " + prof : "Pedido no encontrado");

        System.out.println("\n=== Mínimo y Máximo por ID ===");
        System.out.println("Menor ID: " + arbol.obtenerMinimo());
        System.out.println("Mayor ID: " + arbol.obtenerMaximo());
        System.out.println("Total de nodos en el ABB: " + arbol.contarNodos());

        System.out.println("\n=== Eliminar raíz ID 50 y verificar InOrden ===");
        arbol.eliminar(50);
        arbol.mostrarInOrden();
    }
}
