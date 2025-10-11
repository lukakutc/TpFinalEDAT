package TpoRapido.Grafo;

public class NodoAdy {
//ATRIBBUTOS
    //Vertice es la referncia al Nodo Vertice.
    NodoVertice vertice;
    //adyacente es el siguiente nodo adyacente en la lista de adyacentes del vertice.
    NodoAdy siguienteAdy;
    //etiqueta es el peso o costo de la arista que conecta el vertice con este adyacente.
    int etiqueta;
    //se guarda en nodo adyacente, ya que este mismo pertenece al  nodo vertice, y
    //y justamente tambien este tiene el destino.
    //o sea, este nodo es que el que establece la conexion entre el vertice origen (el que contiene este nodo)
    //y el vertice destino (el que contiene el nodo vertice al que apunta este nodo adyacente)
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