package TpoRapido.Grafo;

public class Grafo {
    private NodoVertice inicio;

    public Grafo() {
        this.inicio = null;
    }

    // metodos
    public boolean insertarVertice(Object elemento) {
        // si no existe el vertice con mismo elemento, entonces lo creo.
        boolean exito = false;
        NodoVertice aux = ubicarVertice(elemento);
        if (aux == null) {
            this.inicio = new NodoVertice(elemento, this.inicio, null);
            // engancho nuevo nodo al inicio.
            // seteo como nuevo inicio el nuevo nodo.
            exito = true;
        }
        return exito;
    }

    private NodoVertice ubicarVertice(Object elemento) {
        // busca el vertice con el elemento, y lo devuelve si lo encuentra.
        NodoVertice aux = this.inicio;
        NodoVertice res = null;
        boolean encontrado = false;
        while (aux != null && !encontrado) {
            if (aux.getElemento().equals(elemento)) {
                encontrado = true;
                res = aux;
            } else {
                aux = aux.getSiguienteVertice();
            }
        }
        return res;
    }

    // Recordar que estamos hablando de un grafo etiquetado donde
    // La etiqueta es? los kilometros entre estacion y estacion
    public boolean insertarArco(Object elemOrigen, Object elemDestino, int etiqueta) {
        // inserta un arco entre dos vertices ya existentes.
        return insertarArcoAux(elemOrigen, elemDestino, etiqueta);
    }

    private boolean insertarArcoAux(Object elemOrigen, Object elemDestino, int etiqueta) {
        boolean exito = false;
        NodoVertice auxOrigen = null;
        NodoVertice auxDestino = null;
        NodoVertice aux = this.inicio;

        while (!(auxDestino != null && auxOrigen != null) && aux != null) {
            // busco nodo destino y nodo origen en un mismo recorrido
            if (aux.getElemento().equals(elemOrigen)) {
                auxOrigen = aux;
            }
            if (aux.getElemento().equals(elemDestino)) {
                auxDestino = aux;
            }
            aux = aux.getSiguienteVertice();
        }
        if (auxOrigen != null && auxDestino != null) {
            // Verificamos si no queremos insertar un arco repetido buscando en el origen el
            // destino como adyacante
            if (ubicarEnlace(elemOrigen, elemDestino) == null) {
                NodoAdy auxAdy = auxOrigen.getPrimerAdy();
                // creo nuevo adyacente con destino destino, y etiqueta etiqueta.
                auxOrigen.setPrimerAdy(new NodoAdy(auxDestino, etiqueta));
                // lo enlazo a la lista denodos anterior.
                auxOrigen.getPrimerAdy().setSiguienteAdy(auxAdy);

                auxAdy = auxDestino.getPrimerAdy();
                // creo nuevo nodo adyacente con destino al origen.
                auxDestino.setPrimerAdy(new NodoAdy(auxOrigen, etiqueta));
                // lo pongo como el primer adyacente.
                auxDestino.getPrimerAdy().setSiguienteAdy(auxAdy);
                exito = true;

            } else {
                exito = false;
            }
        }
        return exito;
    }

    private NodoAdy ubicarEnlace(Object origen, Object destino) {

        NodoVertice nodoOrigen = ubicarVertice(origen);
        NodoAdy aux;
        if (nodoOrigen == null) {
            aux = null; // No existe el vértice origen, por tanto no hay arco.
        }
        aux = nodoOrigen.getPrimerAdy();
        boolean encontrado = false;
        while (aux != null && !encontrado) {
            if (aux.getVertice().getElemento().equals(destino)) {
                encontrado = true;
            } else {
                aux = aux.getSiguienteAdy();
            }
        }
        return aux;
    }

    // para elimiinar arco no necesitamos tener la etiqueta.
    // ya que solo puede haber un arco desde un nodo hacia otro
    public boolean eliminarArco(Object elemOrigen, Object elemDestino) {
        // analizalo. primero buscamos el nodo origen. una vez
        boolean exito = false;
        NodoVertice nodoOrigen = ubicarVertice(elemOrigen);
        NodoVertice nodoDestino = null;
        // si existe el nodo origen
        if (nodoOrigen != null) {
            NodoAdy auxOrigen = nodoOrigen.getPrimerAdy();
            // Si la lista de adyacentes no esta vacia
            if (auxOrigen != null) {
                // me fijo si el nodoDestino es el primer elemento de la lista
                if (auxOrigen.getVertice().getElemento().equals(elemDestino)) {
                    // si el primer nodo adyacente es el destino
                    // guardo el vertice.
                    nodoDestino = auxOrigen.getVertice();

                    auxOrigen = auxOrigen.getSiguienteAdy(); // elimino de destino a origen
                    exito = true;
                } else {
                    // sino es en la primera posicion
                    boolean encontrado = false;
                    while (auxOrigen.getSiguienteAdy() != null && !encontrado) {
                        // cuando encuentro al nodo adyacente anterior, lo engancho con el siguiente de
                        // buscado
                        // elimino de origen a destino
                        if (auxOrigen.getSiguienteAdy().getVertice().getElemento().equals(elemOrigen)) {
                            // guardo el nodo destino
                            nodoDestino = auxOrigen.getSiguienteAdy().getVertice();
                            // elimino de la lista de adyacentes de origen
                            auxOrigen.setSiguienteAdy(auxOrigen.getSiguienteAdy().getSiguienteAdy());
                            exito = true;
                            encontrado = true;
                        } else {
                            auxOrigen = auxOrigen.getSiguienteAdy();
                        }
                        // termino de eliminar de origen a destino.
                    }
                }

                // si ya elimine de origen a destino ahora elimino de destino a origen
                if (nodoDestino != null) {
                    NodoAdy auxDestino = nodoDestino.getPrimerAdy();
                    // si la lista de adyacentes no esta vacia
                    if (auxDestino != null) {
                        // si el elemento origen esta en el primer adyacente
                        if (auxDestino.getVertice().getElemento().equals(elemOrigen)) {
                            auxDestino.setSiguienteAdy(auxDestino.getSiguienteAdy().getSiguienteAdy());
                        } else { // si el elemento origen esta en el resto de la lista de adyacentes.
                            boolean encontrado = false;
                            while (auxDestino.getSiguienteAdy() != null && !encontrado) {
                                if (auxDestino.getSiguienteAdy().getVertice().getElemento().equals(elemOrigen)) {
                                    // si encontramos el nodo conectamos el anterior con el siguiente al elemOrigen
                                    // DEBEMOS encontrarlo porque es un grafo bidireccional
                                    auxDestino.setSiguienteAdy(auxDestino.getSiguienteAdy().getSiguienteAdy());
                                    ;
                                    encontrado = true;
                                } else {
                                    auxDestino = auxDestino.getSiguienteAdy();
                                }
                            }
                        }
                    }
                }
            }
        }
        return exito;
    }



    // hacelo vos porque no se entiende nada.

    public String toString() {
        return toStringAux();
    }

    private String toStringAux() {
        NodoVertice aux = inicio;
        String cad = "";
        while (aux != null) {
            // Por cada vertice del grafo, escribo sus arcos hacia otros vertices.
            cad += "Nodo vertice: " + aux.getElemento() + ". Enlaces a: ";
            NodoAdy auxAdy = aux.getPrimerAdy();
            while (auxAdy != null) {
                cad += auxAdy.getVertice().getElemento() + " tag: " + auxAdy.getEtiqueta() + " - ";
                auxAdy = auxAdy.getSiguienteAdy();
            }
            cad += "\n";
            aux = aux.getSiguienteVertice();
        }
        return cad;
    }

}
