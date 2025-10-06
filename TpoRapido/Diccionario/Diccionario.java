package TpoRapido.Diccionario;

import estructuras.lineales.lista.Lista;

public class Diccionario {
    private NodoAVLDicc raiz;

    public Diccionario(){
        this.raiz = null;
    } 

    private NodoAVLDicc balancear (NodoAVLDicc nodo){
        int balanceP = nodo.getBalance();
        int balanceH;
        NodoAVLDicc hijo;
        if(balanceP>1){
            //busco el del hijo izq
            hijo = nodo.getIzquierdo();
            balanceH = hijo.getBalance();
            if(balanceH >= 0){
                //es rotacion simple a derecha
                nodo = rotarADerecha(nodo);
            }else{
                //es rotacion doble izq-der
                hijo = rotarAIzquierda(hijo);
                nodo.setIzquierdo(hijo);
                nodo = rotarADerecha(nodo);
            }
        }else if(balanceP<-1){
            //busco el del hijo der
            hijo = nodo.getDerecho();
            balanceH = hijo.getBalance();
            if(balanceH >= 0){
                //es rotacion doble der-izq
                hijo = rotarADerecha(hijo);
                nodo.setDerecho(hijo);
                nodo = rotarAIzquierda(nodo);
            }else{
                //es rotacion simple a izquierda
                nodo = rotarAIzquierda(nodo);
            }
        }
        return nodo;
    }

    private NodoAVLDicc rotarAIzquierda (NodoAVLDicc nodo){
        NodoAVLDicc nuevoPadre = nodo.getDerecho();
        nodo.setDerecho(nuevoPadre.getIzquierdo());
        nuevoPadre.setIzquierdo(nodo);
        nodo.recalcularAltura();
        nuevoPadre.recalcularAltura();
        return nuevoPadre;
    }

    private NodoAVLDicc rotarADerecha (NodoAVLDicc nodo){
        NodoAVLDicc nuevoPadre = nodo.getIzquierdo();
        nodo.setIzquierdo(nuevoPadre.getDerecho());
        nuevoPadre.setDerecho(nodo);
        nodo.recalcularAltura();
        nuevoPadre.recalcularAltura();
        return nuevoPadre;
    }


    public boolean insertar (Comparable clave, Object dato){
        boolean exito = true;
        if(this.raiz == null){
            raiz = new NodoAVLDicc(clave, dato);
        }else{
            exito = insertarAux (raiz, clave, dato);
            raiz = balancear(raiz);
        }
        return exito;
    }

    private boolean insertarAux (NodoAVLDicc nodo, Comparable clave, Object dato){
        boolean verifica = true;
        NodoAVLDicc nuevoHijo;
        if(clave.compareTo(nodo.getClave()) == 0){
            //ya existe el elemento, no se puede agregar
            verifica = false;
        }else if(clave.compareTo(nodo.getClave()) < 0){
            //es menor que nodo, va al subarbol izquierdo
            if(nodo.getIzquierdo() != null){
                verifica = insertarAux(nodo.getIzquierdo(), clave, dato);
                //balanceo a la vuelta
                nuevoHijo = balancear(nodo.getIzquierdo());
                nodo.setIzquierdo(nuevoHijo);
            }else{
                NodoAVLDicc nuevo = new NodoAVLDicc(clave, dato);
                nodo.setIzquierdo(nuevo);
            }
        }else{
            //es mayor que nodo, va al subarbol derecho
            if(nodo.getDerecho() != null){
                verifica = insertarAux(nodo.getDerecho(), clave, dato);
                //balanceo a la vuelta 
                nuevoHijo = balancear(nodo.getDerecho());
                nodo.setDerecho(nuevoHijo);
            }else{
                NodoAVLDicc nuevo = new NodoAVLDicc(clave, dato);
                nodo.setDerecho(nuevo);
            }
        }
        return verifica;
    }


    public boolean eliminar (Comparable clave){
        boolean exito = false;
        if(this.raiz != null){
            if(raiz.getClave().compareTo(clave) == 0){
                exito = true;
                if(esHoja(raiz)){
                    raiz = null;
                }else{
                    eliminaNodo(raiz);
                    raiz = balancear(raiz);
                }
            }else{
                exito = eliminarAux(raiz, clave);
                raiz = balancear(raiz);
            }        
        }
        return exito;
    }

    private boolean eliminarAux (NodoAVLDicc nodo, Comparable clave){
        //busca el elemento a eliminar, siempre desde su padre
        boolean exito = false;
        NodoAVLDicc hijo;
        if(nodo.getClave().compareTo(clave) > 0){
            //busca por izquierda
            hijo = nodo.getIzquierdo();
            if(hijo != null){
                if(hijo.getClave().compareTo(clave) == 0){
                    //elimina
                    if(esHoja(hijo)){
                        nodo.setIzquierdo(null);
                    }else{
                        eliminaNodo(hijo);
                        nodo.setIzquierdo(balancear(hijo));
                    }
                    exito = true;
                }else{
                    exito = eliminarAux(hijo, clave);
                    nodo.setIzquierdo(balancear(hijo));
                }
            }
        }else{
            //busca por derecha
            hijo = nodo.getDerecho();
            if(hijo != null){
                if(hijo.getClave().compareTo(clave) == 0){
                    //elimina
                    if(esHoja(hijo)){
                        nodo.setDerecho(null);
                    }else{
                        eliminaNodo(hijo);
                        nodo.setDerecho(balancear(hijo));
                    }
                    exito = true;
                }else{
                    exito = eliminarAux(hijo, clave);
                    nodo.setDerecho(balancear(hijo));
                }
            }
        }
        return exito;
    }

    private void eliminaNodo(NodoAVLDicc nodo){
        //se le pasa por parametro el subarbol entero cuya raiz (nodo) hay que eliminar
        //elige el mejor candidato recursivamente y reemplaza la raiz (nodo)
        NodoAVLDicc hijo;
        Comparable candidato;
        if(nodo.getIzquierdo() != null){
            //busco el mayor de los menores (por izquierda)
            hijo = nodo.getIzquierdo();
            if(hijo.getDerecho() != null){
                candidato = buscaCandidato(hijo, 'd');
                //ya se balanceo el arbol
            }else{
                //se queda con el primer hijo izquierdo porque este no tiene derecho
                candidato = hijo.getClave();
                nodo.setIzquierdo(hijo.getIzquierdo());
            }
            //intercambio el elemento de la raiz con el candidato ya eliminado
            nodo.setClave(candidato);

        }else if(nodo.getDerecho() != null){
            //busco el menor de los mayores (por derecha)
            hijo = nodo.getDerecho();
            if(hijo.getIzquierdo() != null){
                candidato = buscaCandidato(hijo, 'i');
                //ya se balanceo el arbol
            }else{
                //se queda con el primer hijo derecho porque este no tiene izquierdo
                candidato = hijo.getClave();
                nodo.setDerecho(hijo.getDerecho());
            }
            //intercambio el elemento de la raiz con el candidato ya eliminado
            nodo.setClave(candidato);
        }
    }

    private Comparable buscaCandidato(NodoAVLDicc nodo, char lado){
        //busca el candidato y lo elimina, retorna el elemento por el que se debe reemplazar el nodo a eliminar
        NodoAVLDicc hijo;
        Comparable candidato = null;
        if(lado == 'd'){
            hijo = nodo.getDerecho();
            if(hijo.getDerecho() != null){
                candidato = buscaCandidato(hijo, lado);
                balancear(hijo);
            }else{
                candidato = hijo.getClave();
                nodo.setDerecho(hijo.getIzquierdo());
                nodo.recalcularAltura();
            }

        }else if(lado == 'i'){
            hijo = nodo.getIzquierdo();
            if(hijo.getIzquierdo() != null){
                candidato = buscaCandidato(hijo, lado);
                balancear(hijo);
            }else{
                candidato = hijo.getClave();
                nodo.setIzquierdo(hijo.getDerecho());
                nodo.recalcularAltura();
            }
        }
        return candidato;
    }

    private boolean esHoja(NodoAVLDicc nodo){
        return (nodo.getIzquierdo() == null && nodo.getDerecho() == null);
    }


//dividirlo en listar claves y otro que sea listar datos.
    public Lista listarClaves(){
        //inorden ya que devuelve la lista ordenada.
        Lista listaClaves = new Lista();
        if(this.raiz != null){
            listarClavesAux(this.raiz, listaClaves);
        }
        return listaClaves;
    }

    private void listarClavesAux (NodoAVLDicc nodo, Lista lista){

        if(nodo.getIzquierdo() != null){
            //visita primero el hijo izquierdo
            listarClavesAux(nodo.getIzquierdo(), lista);
        }

        lista.insertar(nodo.getClave(), lista.longitud()+1);
        //luego la raiz
        
        if(nodo.getDerecho() != null){
            //luego el hijo derecho
            listarClavesAux(nodo.getDerecho(), lista);
        }
    }

    public Lista listarDatos(){
        //inorden ya que devuelve la lista ordenada.
        Lista listaDatos = new Lista();
        if(this.raiz != null){
            listarDatosAux(this.raiz, listaDatos);
        }
        return listaDatos;
    }

    private void listarDatosAux (NodoAVLDicc nodo, Lista lista){

        if(nodo.getIzquierdo() != null){
            //visita primero el hijo izquierdo
            listarDatosAux(nodo.getIzquierdo(), lista);
        }

        lista.insertar(nodo.getDato(), lista.longitud()+1);
        //luego la raiz
        
        if(nodo.getDerecho() != null){
            //luego el hijo derecho
            listarDatosAux(nodo.getDerecho(), lista);
        }
    }

    public Object obtenerDato(Comparable clave){
        Object dato = null;
        if(this.raiz!=null){
            dato = obtenerDatoAux(this.raiz, clave);
        }
        return dato;
    }
    private Object obtenerDatoAux(NodoAVLDicc nodo, Comparable clave){
        Object dato = null;

        if(nodo!=null){
            if(nodo.getClave().compareTo(clave)==0){
                dato = nodo.getDato();
            }else if(nodo.getClave().compareTo(clave)>0){
                dato = obtenerDatoAux(nodo.getDerecho(),clave);
            }else{
                dato = obtenerDatoAux(nodo.getIzquierdo(),clave);
            }
        }

        return dato;
    }


    public boolean existeClave (Comparable clave){
        boolean exito = false;
        if(this.raiz != null){
            exito = existeClaveAux(raiz, clave);
        }
        return exito;
    }

    private boolean existeClaveAux (NodoAVLDicc nodo, Comparable clave){
        boolean exito = false;
        if(nodo.getClave().compareTo(clave) == 0){
            exito = true;
        }else if (nodo.getClave().compareTo(clave) < 0){
            //elem es mayor que nodo
            if(nodo.getDerecho() != null) exito = existeClaveAux(nodo.getDerecho(), clave);
        }else{
            //elem es menor que nodo
            if(nodo.getIzquierdo() != null) exito = existeClaveAux(nodo.getIzquierdo(), clave);
        }
        return exito;
    }

    public boolean esVacio(){
        return this.raiz == null;
    }

    public void vaciar(){
        this.raiz = null;
    }
}