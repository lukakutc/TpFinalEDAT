package estructuras.conjuntistas;

public class ArbolBB {
    //arbol binario de busqueda.
    //todo nodo, tiene elementos menores en su subarbol izquierdo
    //y elementos mayores en su sub arbol derecho.
    
    NodoAbb raiz;

    public ArbolBB(){
        this.raiz = null;
    }

    public boolean pertenece(Comparable elemento){
        return perteneceAux(this.raiz, elemento);
    }

    private boolean perteneceAux(NodoAbb n, Comparable elemento){
        boolean exito = false;
        if(n.getElemento().compareTo(elemento)==0){
            exito = true;
        }else if(n.getElemento().compareTo(elemento)>0){
            if(n.getIzquierdo()!=null){
                exito = perteneceAux(n.getIzquierdo(),elemento);
            }
        }else if(n.getElemento().compareTo(elemento)<0){
            if(n.getDerecho()!=null){
                exito = perteneceAux(n.getDerecho(),elemento);
            }
        }

        return exito;
    }
}
