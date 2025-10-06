package estructuras.conjuntistas;

public class NodoAbb {
    Comparable elemento;
    NodoAbb izquierdo;
    NodoAbb derecho;

    public NodoAbb(Comparable elemento){
        this.elemento = elemento;
        this.izquierdo = null;
        this.derecho = null;
    }

    public Comparable getElemento() {
        return elemento;
    }

    public void setElemento(Comparable elemento) {
        this.elemento = elemento;
    }

    public NodoAbb getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(NodoAbb izquierdo) {
        this.izquierdo = izquierdo;
    }

    public NodoAbb getDerecho() {
        return derecho;
    }

    public void setDerecho(NodoAbb derecho) {
        this.derecho = derecho;
    }

    
}
