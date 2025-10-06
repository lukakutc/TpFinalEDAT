package TpoRapido.Grafo;

public class Grafo {
    private NodoVertice inicio;

    public Grafo() {
        this.inicio = null;
    }

    // insertar el vertice en el grafo. Lo inserta al final de la lista de vertices.
    // no admite vertices repetidos
    public boolean insertarVertice(Object elemento) {
        boolean exito = true;
        if (inicio == null) {
            // Si grafo vacio inserto como inicio
            inicio = new NodoVertice(elemento);
        } else {
            // sino recorro para insertar al final, verificando que no se repita el
            // elemento.
            NodoVertice aux = this.inicio;
            boolean encontrado = false;
            boolean insertado = false;
            while (!encontrado && !insertado && aux != null) {
                if (aux.getElemento().equals(elemento)) {
                    // si se encuentra el elemento no se puede insertar.
                    encontrado = true;
                    exito = false;
                } else {
                    // si no se encuentra sigo recorriendo hasta el final. hay dos opciones, inserto
                    // al final o al principio uego de verificar.
                    // opto por insertar al final
                    // la catedra lo verifica de principio a fin con un metodo auxiliar y despues lo
                    // inserta al inicio.
                    if (aux.getSiguienteVertice() == null) {
                        // si el siguiente vertice es null, lo insertamos como siguiente vertice del
                        // nodo actual
                        aux.setSiguienteVertice(new NodoVertice(elemento));
                        insertado = true;
                    } else {
                        aux = aux.getSiguienteVertice();
                    }
                }
            }
        }
        return exito;
    }

    public boolean eliminarVertice(Object elemento) {
        //
        boolean exito = false;
        if (this.inicio != null) {
            // si el grafo es no vacio, busco el vertice
            NodoVertice aux = this.inicio;
            boolean encontrado = false;
            while (aux != null & !encontrado) {
                if (aux.getElemento().equals(elemento)) {
                    // encontre el elemento, procedo a eliminar
                    encontrado = true;
                    eliminarArcos(aux); // este elemento elimina los arcos desde el nodo hacia los demas y desde los
                                        // demas hacia el.
                } else {
                    // sino lo encontre, avanzo en la lista.
                    aux = aux.getSiguienteVertice();
                }
            }
        }

        return exito;
    }

    private void eliminarArcos(NodoVertice nodo) {

        NodoAdy aux = nodo.getPrimerAdy();
        while (aux != null) {
            //recorro cada nodo hasta que sea vacio

            aux = aux.getSiguienteAdy();
        }

    }

    public boolean eliminarArco(Object origen, Object destino){
        boolean exito = false;
        boolean encontrado = false;
        NodoAdy aux = origen.getPrimerAdy();
        //recorro la lista de adyacencia hasta encontrar el elemento, si lo encuentro eliminio
        while(aux!=null && !encontrado){
            if(aux.getVertice)
        }
        return exito;
    }
    //aca hay un tema de que pasar por parametro si el nodo, el origen, o que mieeeeeerda pasar.
    //ahora revisamos pero el concepto es excelente. hoy terminas grafos.
    //vas bien.
    /*1.buscar vertice a eliminar
    2. recorrer la lista de nodos adyacentes, Y PARA TODO NODO llamar al metodo eliminarArco, con el nodo vertice contenido en
    nodo adyacente como origen, y el nodo a eliminar con destino.
    luego llamar al mismo metodo eliminarArco con el nodo adyacente como destsino y el nodo a eliminar como origen
     
     */
}
