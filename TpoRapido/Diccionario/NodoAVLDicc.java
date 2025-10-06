package TpoRapido.Diccionario;

public class NodoAVLDicc {
    private Comparable clave;
    private Object dato;
    private int altura;
    private NodoAVLDicc izq;
    private NodoAVLDicc der;

    //los nodos componer el AVL pero el que maneja la logica es justamente el AVL por lo tanto, el nodo no es el que verifica lo de la clave. el avl si

    public NodoAVLDicc (Comparable clave,Object dato){
        this.clave = clave;
        this.dato = dato;
        this.izq = null;
        this.der = null;
        altura = 0;
    }

    
    public Object getDato (){
        return this.dato;
    }
    public void setDato(Object dato){
        this.dato = dato;
    }
    public Comparable getClave(){
        return this.clave;
    }
    public void setClave(Comparable clave){
        this.clave = clave;
    }

    public NodoAVLDicc getIzquierdo(){
        return this.izq;
    }

    public NodoAVLDicc getDerecho(){
        return this.der;
    }


    public void setIzquierdo (NodoAVLDicc izquierdo){
        this.izq = izquierdo;
    }

    public void setDerecho (NodoAVLDicc derecho){
        this.der = derecho;
    }

    public int getAltura (){
        return this.altura;
    }

    


    public void recalcularAltura(){
        int altIzq = -1, altDer = -1;
        if(izq != null){
            if(der != null){
                if(izq.getAltura() > der.getAltura()){
                    this.altura = izq.getAltura() + 1;
                }else{
                    this.altura = der.getAltura() + 1;
                }
            }else{
                this.altura = izq.getAltura() +1;
            }
        }else{
            if(der != null){
                this.altura = der.getAltura() + 1;
            }else{
                this.altura = 0;
            }
        }
    }

    public int getBalance(){
        this.recalcularAltura();
        int balance = 0;
        if(izq != null){
            if(der != null){
                //tiene ambos hijos
                balance = izq.getAltura() - der.getAltura();
            }else{
                //tiene solo izquierdo
                balance = izq.getAltura() + 1;
            }
        }else{
            if(der != null){
                //tiene solo derecho
                balance = -1 - der.getAltura();
            } //else no tiene ninguno
        }
        return balance;
    }
}
