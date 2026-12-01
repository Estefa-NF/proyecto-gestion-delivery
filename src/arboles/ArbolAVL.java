package arboles;

import dinamico.Pedido;

public class ArbolAVL {
    private NodoAVL raiz;

    public int altura(NodoAVL nodo) {
        return (nodo == null) ? 0 : nodo.altura;
    }

    public int obtenerFactorBalance(NodoAVL nodo) {
        if (nodo == null) {
            return 0;
        }
        return altura(nodo.izquierdo) - altura(nodo.derecho);
    }

    private void actualizarAltura(NodoAVL nodo) {
        if (nodo != null) {
            nodo.altura = 1 + Math.max(altura(nodo.izquierdo), altura(nodo.derecho));
        }
    }

    private NodoAVL rotarDerecha(NodoAVL y) {
        if (y == null || y.izquierdo == null) {
            return y;
        }
        NodoAVL x = y.izquierdo;
        NodoAVL t2 = x.derecho;

        x.derecho = y;
        y.izquierdo = t2;

        actualizarAltura(y);
        actualizarAltura(x);
        return x;
    }

    private NodoAVL rotarIzquierda(NodoAVL x) {
        if (x == null || x.derecho == null) {
            return x;
        }
        NodoAVL y = x.derecho;
        NodoAVL t2 = y.izquierdo;

        y.izquierdo = x;
        x.derecho = t2;

        actualizarAltura(x);
        actualizarAltura(y);
        return y;
    }

    private NodoAVL balancear(NodoAVL nodo, int claveInsertada) {
        if (nodo == null) {
            return null;
        }
        actualizarAltura(nodo);
        int fb = obtenerFactorBalance(nodo);

        if (fb > 1 && nodo.izquierdo != null && claveInsertada < nodo.izquierdo.pedido.getIdPedido()) {
            return rotarDerecha(nodo);
        }

        if (fb < -1 && nodo.derecho != null && claveInsertada > nodo.derecho.pedido.getIdPedido()) {
            return rotarIzquierda(nodo);
        }

        if (fb > 1 && nodo.izquierdo != null && claveInsertada > nodo.izquierdo.pedido.getIdPedido()) {
            nodo.izquierdo = rotarIzquierda(nodo.izquierdo);
            return rotarDerecha(nodo);
        }

        if (fb < -1 && nodo.derecho != null && claveInsertada < nodo.derecho.pedido.getIdPedido()) {
            nodo.derecho = rotarDerecha(nodo.derecho);
            return rotarIzquierda(nodo);
        }

        return nodo;
    }

    public void insertar(Pedido pedido) {
        if (pedido == null) {
            return;
        }
        raiz = insertarRec(raiz, pedido);
    }

    private NodoAVL insertarRec(NodoAVL actual, Pedido pedido) {
        if (actual == null) {
            return new NodoAVL(pedido);
        }

        int nuevaClave = pedido.getIdPedido();
        int actualClave = actual.pedido.getIdPedido();

        if (nuevaClave < actualClave) {
            actual.izquierdo = insertarRec(actual.izquierdo, pedido);
        } else if (nuevaClave > actualClave) {
            actual.derecho = insertarRec(actual.derecho, pedido);
        } else {
            actual.pedido = pedido;
            return actual;
        }

        return balancear(actual, nuevaClave);
    }

    public void eliminar(int id) {
        raiz = eliminarRec(raiz, id);
    }

    private NodoAVL eliminarRec(NodoAVL actual, int id) {
        if (actual == null) {
            return null;
        }

        int actualClave = actual.pedido.getIdPedido();
        if (id < actualClave) {
            actual.izquierdo = eliminarRec(actual.izquierdo, id);
        } else if (id > actualClave) {
            actual.derecho = eliminarRec(actual.derecho, id);
        } else {
            if (actual.izquierdo == null || actual.derecho == null) {
                NodoAVL temp = (actual.izquierdo != null) ? actual.izquierdo : actual.derecho;
                if (temp == null) {
                    return null;
                }
                actual = temp;
            } else {
                NodoAVL sucesor = obtenerMinimo(actual.derecho);
                actual.pedido = sucesor.pedido;
                actual.derecho = eliminarRec(actual.derecho, sucesor.pedido.getIdPedido());
            }
        }

        actualizarAltura(actual);
        int fb = obtenerFactorBalance(actual);

        if (fb > 1 && obtenerFactorBalance(actual.izquierdo) >= 0) {
            return rotarDerecha(actual);
        }
        if (fb > 1 && obtenerFactorBalance(actual.izquierdo) < 0) {
            actual.izquierdo = rotarIzquierda(actual.izquierdo);
            return rotarDerecha(actual);
        }
        if (fb < -1 && obtenerFactorBalance(actual.derecho) <= 0) {
            return rotarIzquierda(actual);
        }
        if (fb < -1 && obtenerFactorBalance(actual.derecho) > 0) {
            actual.derecho = rotarDerecha(actual.derecho);
            return rotarIzquierda(actual);
        }

        return actual;
    }

    private NodoAVL obtenerMinimo(NodoAVL nodo) {
        NodoAVL actual = nodo;
        while (actual != null && actual.izquierdo != null) {
            actual = actual.izquierdo;
        }
        return actual;
    }

    public void mostrarInOrden() {
        inOrdenRec(raiz);
    }

    private void inOrdenRec(NodoAVL actual) {
        if (actual != null) {
            inOrdenRec(actual.izquierdo);
            System.out.println(actual.pedido + " [FB=" + obtenerFactorBalance(actual) + "]");
            inOrdenRec(actual.derecho);
        }
    }
}