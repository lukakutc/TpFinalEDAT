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
    boolean exito = false;
    NodoVertice nodoOrigen = ubicarVertice(elemOrigen);
    NodoVertice nodoDestino = null;
    if (nodoOrigen != null) {
        NodoAdy auxOrigen = nodoOrigen.getPrimerAdy();
        if (auxOrigen != null) {
            if (auxOrigen.getVertice().getElemento().equals(elemDestino)) {
                nodoDestino = auxOrigen.getVertice();
                nodoOrigen.setPrimerAdy(auxOrigen.getSiguienteAdy());
                exito = true;
            } else {
                boolean encontrado = false;
                while (auxOrigen.getSiguienteAdy() != null && !encontrado) {
                    if (auxOrigen.getSiguienteAdy().getVertice().getElemento().equals(elemDestino)) {
                        encontrado = true;
                        nodoDestino = auxOrigen.getSiguienteAdy().getVertice();
                        auxOrigen.setSiguienteAdy(auxOrigen.getSiguienteAdy().getSiguienteAdy());
                        exito = true;
                    } else {
                        auxOrigen = auxOrigen.getSiguienteAdy();
                    }
                }
            }
        }

        // Si se eliminó de origen, ahora eliminamos de destino a origen
        if (exito) {
            // Ahora exito será true solo si también se elimina de destino a origen
            exito = false;
            if (nodoDestino != null) {
                NodoAdy auxDestino = nodoDestino.getPrimerAdy();
                if (auxDestino != null) {
                    if (auxDestino.getVertice().getElemento().equals(elemOrigen)) {
                        nodoDestino.setPrimerAdy(auxDestino.getSiguienteAdy());
                        exito = true;
                    } else {
                        boolean encontrado = false;
                        while (auxDestino.getSiguienteAdy() != null && !encontrado) {
                            if (auxDestino.getSiguienteAdy().getVertice().getElemento().equals(elemOrigen)) {
                                encontrado = true;
                                auxDestino.setSiguienteAdy(auxDestino.getSiguienteAdy().getSiguienteAdy());
                                exito = true;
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
