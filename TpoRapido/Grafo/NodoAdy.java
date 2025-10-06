package TpoRapido.Grafo;

public class NodoAdy {
//ATRIBBUTOS
    NodoVertice vertice;
    NodoAdy siguienteAdy;
    int etiqueta;

    public NodoAdy(NodoVertice vertice, int etiqueta){
        this.vertice = vertice;
        this.etiqueta = etiqueta;
        siguienteAdy = null;
    }

    public NodoVertice getVertice() {
        return vertice;
    }

    public void setVertice(NodoVertice vertice) {
        this.vertice = vertice;
    }

    public NodoAdy getSiguienteAdy() {
        return siguienteAdy;
    }

    public void setSiguienteAdy(NodoAdy siguienteAdy) {
        this.siguienteAdy = siguienteAdy;
    }

    public int getEtiqueta() {
        return etiqueta;
    }

    public void setEtiqueta(int etiqueta) {
        this.etiqueta = etiqueta;
    }
    
    
    
}