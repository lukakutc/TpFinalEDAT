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
    return eliminarArcoAux(elemOrigen, elemDestino);
}

private boolean eliminarArcoAux(Object elemOrigen, Object elemDestino) {
    boolean exito = false;
    
    // Buscar los nodos vértice usando tu método existente
    NodoVertice nodoOrigen = ubicarVertice(elemOrigen);
    NodoVertice nodoDestino = ubicarVertice(elemDestino);
    
    if (nodoOrigen != null && nodoDestino != null) {
        // Eliminar arco en ambas direcciones
        boolean eliminadoOrigen = eliminarArcoDeLista(nodoOrigen, elemDestino);
        boolean eliminadoDestino = eliminarArcoDeLista(nodoDestino, elemOrigen);
        
        exito = eliminadoOrigen && eliminadoDestino;
    }
    
    return exito;
}

/**
 * Método auxiliar para eliminar un arco de la lista de adyacencia de un vértice
 */
private boolean eliminarArcoDeLista(NodoVertice vertice, Object elemDestino) {
    if (vertice == null || vertice.getPrimerAdy() == null) {
        return false;
    }
    
    NodoAdy actual = vertice.getPrimerAdy();
    NodoAdy anterior = null;
    boolean encontrado = false;
    
    // Caso especial: el primer elemento es el que hay que eliminar
    if (actual.getVertice().getElemento().equals(elemDestino)) {
        vertice.setPrimerAdy(actual.getSiguienteAdy());
        return true;
    }
    
    // Buscar en el resto de la lista
    anterior = actual;
    actual = actual.getSiguienteAdy();
    
    while (actual != null && !encontrado) {
        if (actual.getVertice().getElemento().equals(elemDestino)) {
            // Encontrado: saltar este nodo
            anterior.setSiguienteAdy(actual.getSiguienteAdy());
            encontrado = true;
        } else {
            anterior = actual;
            actual = actual.getSiguienteAdy();
        }
    }
    
    return encontrado;
}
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
                cad += auxAdy.getVertice().getElemento() + " tag: " + auxAdy.getEtiqueta() + " ";
                auxAdy = auxAdy.getSiguienteAdy();
            }
            cad += "\n";
            aux = aux.getSiguienteVertice();
        }
        return cad;
    }

}
