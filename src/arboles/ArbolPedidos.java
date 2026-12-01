package arboles;

import dinamico.Pedido;

public class ArbolPedidos {
    private NodoArbol raiz;

    public ArbolPedidos() {
        this.raiz = null;
    }

    public boolean estaVacio() {
        return raiz == null;
    }

    public void insertar(Pedido pedido) {
        if (pedido == null) return;
        raiz = insertarRec(raiz, pedido);
    }

    private NodoArbol insertarRec(NodoArbol actual, Pedido pedido) {
        if (actual == null) {
            return new NodoArbol(pedido);
        }

        int nuevoId = pedido.getIdPedido();
        int actualId = actual.pedido.getIdPedido();

        if (nuevoId < actualId) {
            actual.izquierdo = insertarRec(actual.izquierdo, pedido);
        } else if (nuevoId > actualId) {
            actual.derecho = insertarRec(actual.derecho, pedido);
        } else {
            actual.pedido = pedido;
        }

        return actual;
    }

    public Pedido buscar(int id) {
        return buscarRec(raiz, id);
    }

    private Pedido buscarRec(NodoArbol actual, int id) {
        if (actual == null) {
            return null;
        }

        int actualId = actual.pedido.getIdPedido();
        if (id == actualId) {
            return actual.pedido;
        } else if (id < actualId) {
            return buscarRec(actual.izquierdo, id);
        } else {
            return buscarRec(actual.derecho, id);
        }
    }

    public void eliminar(int id) {
        raiz = eliminarRec(raiz, id);
    }

    private NodoArbol eliminarRec(NodoArbol actual, int id) {
        if (actual == null) {
            return null;
        }

        int actualId = actual.pedido.getIdPedido();
        if (id < actualId) {
            actual.izquierdo = eliminarRec(actual.izquierdo, id);
        } else if (id > actualId) {
            actual.derecho = eliminarRec(actual.derecho, id);
        } else {
            if (actual.izquierdo == null) {
                return actual.derecho;
            }
            if (actual.derecho == null) {
                return actual.izquierdo;
            }

            NodoArbol sucesor = encontrarMinimo(actual.derecho);
            actual.pedido = sucesor.pedido;
            actual.derecho = eliminarRec(actual.derecho, sucesor.pedido.getIdPedido());
        }
        return actual;
    }

    private NodoArbol encontrarMinimo(NodoArbol nodo) {
        while (nodo.izquierdo != null) {
            nodo = nodo.izquierdo;
        }
        return nodo;
    }

    public void mostrarInOrden() {
        if (estaVacio()) {
            System.out.println("El árbol de pedidos está vacío.");
            return;
        }
        inOrdenRec(raiz);
    }

    private void inOrdenRec(NodoArbol actual) {
        if (actual != null) {
            inOrdenRec(actual.izquierdo);
            System.out.println(actual.pedido);
            inOrdenRec(actual.derecho);
        }
    }

    public void mostrarPreOrden() {
        if (estaVacio()) {
            System.out.println("El árbol de pedidos está vacío.");
            return;
        }
        preOrdenRec(raiz);
    }

    private void preOrdenRec(NodoArbol actual) {
        if (actual != null) {
            System.out.println(actual.pedido);
            preOrdenRec(actual.izquierdo);
            preOrdenRec(actual.derecho);
        }
    }

    public void mostrarPostOrden() {
        if (estaVacio()) {
            System.out.println("El árbol de pedidos está vacío.");
            return;
        }
        postOrdenRec(raiz);
    }

    private void postOrdenRec(NodoArbol actual) {
        if (actual != null) {
            postOrdenRec(actual.izquierdo);
            postOrdenRec(actual.derecho);
            System.out.println(actual.pedido);
        }
    }

    public int altura() {
        return alturaRec(raiz);
    }

    private int alturaRec(NodoArbol actual) {
        if (actual == null) {
            return 0;
        }
        int izq = alturaRec(actual.izquierdo);
        int der = alturaRec(actual.derecho);
        return 1 + Math.max(izq, der);
    }


    public int profundidad(int id) {
        return profundidadRec(raiz, id, 0);
    }

    private int profundidadRec(NodoArbol actual, int id, int nivelActual) {
        if (actual == null) {
            return -1;
        }
        int actualId = actual.pedido.getIdPedido();
        if (id == actualId) {
            return nivelActual;
        } else if (id < actualId) {
            return profundidadRec(actual.izquierdo, id, nivelActual + 1);
        } else {
            return profundidadRec(actual.derecho, id, nivelActual + 1);
        }
    }
    public Pedido obtenerMinimo() {
        if (estaVacio()) {
            return null;
        }
        NodoArbol actual = raiz;
        while (actual.izquierdo != null) {
            actual = actual.izquierdo;
        }
        return actual.pedido;
    }

    public Pedido obtenerMaximo() {
        if (estaVacio()) {
            return null;
        }
        NodoArbol actual = raiz;
        while (actual.derecho != null) {
            actual = actual.derecho;
        }
        return actual.pedido;
    }

    public int contarNodos() {
        return contarNodosRec(raiz);
    }

    private int contarNodosRec(NodoArbol actual) {
        if (actual == null) {
            return 0;
        }
        return 1 + contarNodosRec(actual.izquierdo) + contarNodosRec(actual.derecho);
    }
}