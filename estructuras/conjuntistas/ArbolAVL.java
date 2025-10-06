package estructuras.conjuntistas;

public class ArbolAVL {
    NodoAVL raiz;

    public ArbolAVL() {
        this.raiz = null;
    }
    //como tenemos
    //insertar aux, que sino inserta llama al recursivo con el hijo, si nosotros a la vuelta
    //de eso, balanceamos, lo estariamos haciendo en el mismo recorrido que hicimos par ainsertar
    //lo ocual esa bien.
    //Que nos interesa??? insertar, rebalancear, y ACTUALIZAR la altura de cada nodo
    //esto quiere decir que estas 3 operaciones se deben realizar de manera CONJUNTA.
    //a su vez, no necesariamente en EL NODO INSERTADO se debe solo hacer
    //ya que, si insertarmos algo y cambio el arbol, tambien cambian la altura de todos los nodos
    //por lo tanto, el rebalanceo y toda la secuencia, es en todos los nodos del recorrido.


    // implementar el insertar de arbol binario de busqueda y luego rebalancear
    public boolean insertar(Comparable elemento) {
        boolean exito = true;
        if (this.raiz == null) {
            // si arbol vacio inserto raiz
            this.raiz = new NodoAVL(elemento);
        } else {
            exito = insertarAux(this.raiz, elemento);
        }
        return exito;
    }

    private boolean insertarAux(NodoAVL n, Comparable elemento) {
        // este no es el pertenece. aca para insertar tenemos
        // que estar en el padre, no llegar al nodo nulo.
        boolean exito = true;
        if (n.getElemento().compareTo(elemento) == 0) {
            // elemento repetido. no se puede insertar.
            exito = false;
        } else {
            if (n.getElemento().compareTo(elemento) > 0) {
                // si elemento de nodo mayor a elemento, izquierda
                if (n.getIzquierdo() == null) {
                    // si no tiene hijo izquierdo, lo inserto
                    n.setIzquierdo(new NodoAVL(elemento));
                } else {
                    // si ya tiene hijo izquierdo, avanzamos a el
                    exito = insertarAux(n.getIzquierdo(), elemento);
                }
                // VUELTA DE LA RECURSION.
                // aca es donde se debe hacer el balanceo si es necesario.
                //SI BALANCE > 1 O <-1 LLAMO A BALANCEAR. 
                //balancear tiene precondicion
                int balance = balance(n);
                if(balance<-1||balance>1){
                    balancear(n);
                }
            } else {
                // si el elemento de nodo es menor a elemento, derecha
                if (n.getDerecho() == null) {
                    // sino tiene HD lo inserto como HD
                    n.setDerecho(new NodoAVL(elemento));
                } else {
                    // si tiene HD avanzo hacia el
                    exito = insertarAux(n.getDerecho(), elemento);
                }
                int balance = balance(n);
                if(balance<-1||balance>1){
                    balancear(n);
                }
            }
        }

        return exito;
    }

    private NodoAVL balancear(NodoAVL n){
        //PRECONDICION, EL NODO ESTA DESBALANCEADO.
        
    }
    // implementar el eliminar del arbol binario de busqueda y luego rebalancear

    private int balance(NodoAVL n) {
        return alturaAux(n.getIzquierdo()) - alturaAux(n.getDerecho());
    }

    public boolean pertenece(Comparable elemento) {
        return perteneceAux(this.raiz, elemento);
    }

    private boolean perteneceAux(NodoAVL n, Comparable elemento) {
        boolean exito = false;
        if (n != null) {
            if (n.getElemento().compareTo(elemento) == 0) {
                exito = true;
            } else if (n.getElemento().compareTo(elemento) > 0) {
                exito = perteneceAux(n.getIzquierdo(), elemento);
            } else if (n.getElemento().compareTo(elemento) < 0) {
                exito = perteneceAux(n.getDerecho(), elemento);

            }
        }
        return exito;
    }

    public int altura() {
        return alturaAux(this.raiz);
    }

    private int alturaAux(NodoAVL n) {
        int altura = -1;
        if (n != null) {
            // Si no es nulo, es la altura del hijo mas alto mas 1.
            int alturaHI = alturaAux(n.getIzquierdo());
            int alturaHD = alturaAux(n.getDerecho());
            if (alturaHI >= alturaHD) {
                altura = alturaHI + 1;
            } else {
                altura = alturaHD + 1;
            }
        }
        return altura;
    }
}
