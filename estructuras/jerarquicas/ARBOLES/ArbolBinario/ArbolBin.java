package estructuras.jerarquicas.ARBOLES.ArbolBinario;

import estructuras.lineales.lista.Lista;

public class ArbolBin {
    private NodoArbolB raiz;

    public ArbolBin() {
        this.raiz = null;
    }

    public boolean insertar(Object elemNuevo, Object elemPadre, char lugar) {
        boolean exito = true;

        // Si el arbol esta vacío inserto en la raiz
        if (this.raiz == null) {
            this.raiz = new NodoArbolB(elemNuevo, null, null);
        } else {
            // si el arbol no esta vacio, busco al padre para insertarlo como hijo.
            NodoArbolB padre = obtenerNodo(this.raiz, elemPadre);

            if (padre != null) {
                if (lugar == 'I' && padre.getIzquierdo() == null) {
                    padre.setIzquierdo(new NodoArbolB(elemNuevo, null, null));
                } else if (lugar == 'D' && padre.getDerecho() == null) {
                    padre.setDerecho(new NodoArbolB(elemNuevo, null, null));
                } else {
                    exito = false;
                }
            } else {
                exito = false;
            }
        }

        return exito;
    }

    public NodoArbolB obtenerNodo(NodoArbolB nodo, Object elem) {
        // busco a partir del nodo, un nodo en el arbol con elemento elem
        NodoArbolB resultado = null;
        if (nodo != null) {
            if (nodo.getElem().equals(elem)) {
                resultado = nodo;
            } else {
                // si no es el nodo, busco en la rama izquierda
                resultado = obtenerNodo(nodo.getIzquierdo(), elem);
                if (resultado == null) {
                    // sino esta en la rama izquierda busco en la derecha
                    resultado = obtenerNodo(nodo.getDerecho(), elem);
                }
            }
        }
        return resultado;
    }

    public boolean esVacio(){

        return this.raiz==null;
    }




    public Lista listarPreorden() {
        Lista lis = new Lista();
        // si el arbol no es vacio lo listo
        if (this.raiz != null) {
            listarPreordenAux(this.raiz, lis);
        }

        return lis;
    }

    private void listarPreordenAux(NodoArbolB n, Lista lis) {
        if (n != null) {
            // Si el nodo no es nulo lo inserto en la lista
            lis.insertar(n.getElem(), lis.longitud() + 1); // 1

            // recorro hijos en preorden.
            listarPreordenAux(n.getIzquierdo(), lis); // 2
            listarPreordenAux(n.getDerecho(), lis);// 3
        }
    }

    public Lista listarInorden() {
        Lista lis = new Lista();
        // si arbol no vacio lo listo
        if (this.raiz != null) {
            listarInordenAux(this.raiz, lis);
        }

        return lis;
    }

    private void listarInordenAux(NodoArbolB n, Lista lis) {
        // primero hijos izquierdo luego raiz, luego derecho
        if (n != null) {
            listarInordenAux(n.getIzquierdo(), lis);
            lis.insertar(n, lis.longitud() + 1);
            listarInordenAux(n.getDerecho(), lis);

        }
    }

    public Lista listarPosorden() {
        Lista lis = new Lista();

        // si el arbol no es vacio lo listo
        if (this.raiz != null) {
            listarPosordenAux(this.raiz, lis);
        }

        return lis;
    }

    private void listarPosordenAux(NodoArbolB n, Lista lis) {
        // primero ambos hijos luego raiz
        if (n != null) {
            listarPosordenAux(n.getIzquierdo(), lis);
            listarPosordenAux(n.getDerecho(), lis);

            lis.insertar(n.getElem(), lis.longitud() + 1);
        }
    }

}
