package TpoRapido.Grafo;

public class NodoVertice {
    //probablemente asi por lo que pienso
    //Grado del vertica es que grado de entrada tiene mas que grado de salida(cuantos salen + cuantos entra)
    //vertice adyacante en digrafo si a --> b. b adyacente de a, a no es adyacente de b.
    //tal cual o que decias papa.
    //Lista de adyacencia: para cada vertice hay una lista que almacena los elementos adyacentes. entiendo que esta lista es propia del vertice
    //cuando inserto nodo, pongo en lista de adyacencia el nodo al que apunto.
    //cuando elimino nodo, elimino de lista de adyaccente
    private Object elemento;
    private NodoVertice siguienteVertice; //el siguiente vertice de la lista de vertices del grafo
    private NodoAdy primerAdy; //primer adyacente de la lista enlazada de adyacentes al vertice

    //constructor solo con elemento
    public NodoVertice(Object elemento){
        this.elemento = elemento;
        this.siguienteVertice = null;
        this.primerAdy = null;
    }
    //constructor con elemento, siguiente vertice y primer adyacente.
    public NodoVertice(Object elemento, NodoVertice sig, NodoAdy primerAdy){
        this.elemento = elemento;
        this.siguienteVertice = sig;
        this.primerAdy = primerAdy;
    }

    public Object getElemento() {
        return elemento;
    }

    public void setElemento(Object elemento) {
        this.elemento = elemento;
    }

    public NodoVertice getSiguienteVertice() {
        //SIGUIENTE VERTICE DE LA LISTA DE VERTICES DEL GRAFO.
        return siguienteVertice;
    }

    public void setSiguienteVertice(NodoVertice siguienteVertice) {
        this.siguienteVertice = siguienteVertice;
    }

    public NodoAdy getPrimerAdy() {
        //PRIMER ADYACENTE DE LA LISTA DE ADYACENTES DEL VERTICE.
        //primer elemento de la lista de adyacentes del vertice
        return primerAdy;
    }

    public void setPrimerAdy(NodoAdy primerAdy) {
        this.primerAdy = primerAdy;
    }

        
}   
