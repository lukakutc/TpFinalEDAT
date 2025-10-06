package estructuras.conjuntistas;

public class NodoAVL {
    Comparable elemento;
    NodoAVL izquierdo;
    NodoAVL derecho;
    int altura;

    public NodoAVL(Comparable elemento){
        this.elemento = elemento;
        izquierdo = null;
        derecho = null;
        altura = 0;
    }

    public Comparable getElemento() {
        return elemento;
    }

    public void setElemento(Comparable elemento) {
        this.elemento = elemento;
    }

    public NodoAVL getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(NodoAVL izquierdo) {
        this.izquierdo = izquierdo;
    }

    public NodoAVL getDerecho() {
        return derecho;
    }

    public void setDerecho(NodoAVL derecho) {
        this.derecho = derecho;
    }

    
}
