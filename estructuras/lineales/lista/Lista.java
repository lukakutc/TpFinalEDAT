package estructuras.lineales.lista;

public class Lista {
    // atributos
    private int longitud;
    private Nodo cabecera;

    // metodos
    // constructor
    public Lista() {
        cabecera = null;
        longitud = 0;
    }

    public boolean esVacia() {
        return longitud == 0;
    }

    // insertar tiene 3 posibildades: insertar en rango invalido, devuelve false
    // insertar en rango valido (de 2 a longitud+1)
    // insertar en primera lista
    public boolean insertar(Object elemento, int posicion) {
        boolean exito = false;
        if (posicion >= 1 && posicion <= longitud + 1) { // inserto si estoy en el rango adecuado, que es al principio,
                                                         // en medio, o al final de la lista
            exito = true;
            longitud++;
            // se puede insertar. 2 casos.
            // inserto al principio: creo nodo y su enlace es el primer nodo de la lista
            // original
            if (posicion == 1) {
                Nodo nodo = new Nodo(elemento, cabecera); // enlazo nuevo nodo con frente anterior
                cabecera = nodo;
            } else { // inserto en pos distinta de 1
                     // Tengo que recorrer hasta encontrar el nodo ANTERIOR a la posicion. asi lo
                     // coloco inmediatamente despues de ese
                Nodo aux = cabecera;
                int posActual = 1;
                while (posActual < posicion - 1) { // mientras no este en el nodo anterior al requerido repito
                    aux = aux.getEnlace();
                    posActual++;
                }
                // cuando llego a la posicion requerida (posicion-1)
                Nodo nodo = new Nodo(elemento, aux.getEnlace()); // al nuevo nodo le conecto el resto derecho de la
                                                                 // lista
                aux.setEnlace(nodo); // enlazo el nodo anterior al nuevo con el nuevo, que ya tiene enlazada toda la
                                     // nueva lista
            }
        }
        return exito;
    }

    public String toString() {
        String s;
        if (longitud == 0) {
            s = "Lista vacia";
        } else {
            s = "[";

            Nodo aux = cabecera;
            while (aux != null) {
                // Agregar separador ANTES de cada elemento (excepto el primero)
                if (aux != cabecera) {
                    s += ", ";
                }
                s += aux.getElemento().toString();
                aux = aux.getEnlace();
            }
            s += "]";
        }
        return s;
    }

    // vamos con eliminar. que casos hay?
    // 1. eliminar primera posicion (cabecera = cabecera.getEnlace());
    // 2. eliminar cualq otra posicion (1<pos<=longitud)
    // 3. posicion invalida. (pos < 1 || pos > longitud)
    public boolean eliminar(int pos) {
        boolean exito = false;
        // no se puede eliminar.
        if (pos >= 1 && pos <= longitud) {
            // se puede eliminar
            exito = true;
            longitud--;
            if (pos == 1) {
                cabecera = cabecera.getEnlace(); // si es un solo elemento el enlace sera nulo, la lista queda vacia.
            } else {
                // otro caso que no sea primer posicion
                // me paro en la posicion anterior, y reconecto con el enlace del elemento a
                // eliminar.
                Nodo aux = cabecera;
                int posActual = 1;
                while (posActual != pos - 1) {
                    posActual++;
                    aux = aux.getEnlace();
                }
                // cuando llego al nodo anterior al de la posicion, lo enlazo con el enlace del
                // nodo a eliminar (lo salteo)
                aux.setEnlace(aux.getEnlace().getEnlace());
                // que pasa cuando elimino ultima posicion? por ejemplo 4. me paro en 3, y le
                // enlazo el enlace de 4 (nulo), esta bien.
            }
        }
        return exito;
    }

    public Object recuperar(int pos) {
        // devuelve el elemento de la posicion.
        // si la posición no es valida devuelve null
        Object elemento = null;
        if (pos >= 1 && pos <= longitud) { // si posicion valida
            // recorro hasta el nodo anterior a la posicion para obtener el elemento
            int posAux = 1;
            Nodo aux = this.cabecera;
            while (posAux < pos) { // paro cuando la posAux = pos
                aux = aux.getEnlace();
                posAux++;
            }
            elemento = aux.getElemento();
        }

        return elemento;
    }

    public int longitud() {
        return longitud;
    }

    public int localizar(Object elemento) {
        // dado un elemento encuentra su posicion en la lista. si no esta devuelve -1
        boolean encontrado = false;
        int pos = 1;
        Nodo aux = this.cabecera;

        while (aux != null && !encontrado) {
            if (aux.getElemento().equals(elemento)) {
                encontrado = true;
            } else {
                pos++;
                aux = aux.getEnlace();
            }
        }

        if (!encontrado)
            pos = -1;

        return pos;
    }

    public Lista clone() {
        Lista clon = new Lista();
        if (this.cabecera != null) {
            // Clonar el primer nodo
            clon.cabecera = new Nodo(this.cabecera.getElemento(), null);
            clon.longitud = 1;

            Nodo auxOriginal = this.cabecera.getEnlace();
            Nodo auxClon = clon.cabecera;

            // Clonar los nodos restantes
            while (auxOriginal != null) {
                Nodo nuevoNodo = new Nodo(auxOriginal.getElemento(), null);
                auxClon.setEnlace(nuevoNodo);
                auxClon = auxClon.getEnlace();
                auxOriginal = auxOriginal.getEnlace();
                clon.longitud++;
            }
        }
        return clon;
    }

}
