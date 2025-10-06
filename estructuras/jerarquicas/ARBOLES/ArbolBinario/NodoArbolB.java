package estructuras.jerarquicas.ARBOLES.ArbolBinario;

public class NodoArbolB{ //declaradcion del TDA
    //atributos
    private Object elem; //el elemento que almacena el nodo
    //enlace a hijo izquierdo e hijo derecho
    private NodoArbolB izquierdo;
    private NodoArbolB derecho;
    
    public NodoArbolB(Object elem, NodoArbolB izq, NodoArbolB der){
        this.elem  = elem;
        this.izquierdo = izq;
        this.derecho = der;
    }

    public Object getElem() {
        return elem;
    }

    public void setElem(Object elem) {
        this.elem = elem;
    }

    public NodoArbolB getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(NodoArbolB izquierdo) {
        this.izquierdo = izquierdo;
    }

    public NodoArbolB getDerecho() {
        return derecho;
    }

    public void setDerecho(NodoArbolB derecho) {
        this.derecho = derecho;
    }    
} 