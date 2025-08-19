package ArbolBinario_Cadena;

public class ArbolCadenas {

    private NodoCadena raiz;

    public ArbolCadenas() {

    }

    public boolean existe(String busqueda) {
        return existe(this.raiz, busqueda);
    }

    private boolean existe(NodoCadena n, String busqueda) {
        if (n == null) {
            return false;
        }
        if (n.getDato().equals(busqueda)) {
            return true;
        } else if (busqueda.compareTo(n.getDato()) < 0) {
            return existe(n.getIzquierda(), busqueda);
        } else {
            return existe(n.getDerecha(), busqueda);
        }

    }
    //MÉTODO PRINCIPAL PARA INSERTAR NODOS
    public void insertar(String dato) {
        if (this.raiz == null) {
            this.raiz = new NodoCadena(dato);
        } else {
            this.insertar(this.raiz, dato);
        }
    }
    //MÉTODO AUXILIAR PARA INSERTAR NODOS
    private void insertar(NodoCadena padre, String dato) {
        if (dato.compareTo(padre.getDato()) > 0) {
            if (padre.getDerecha() == null) {
                padre.setDerecha(new NodoCadena(dato));
            } else {
                this.insertar(padre.getDerecha(), dato);
            }
        } else {
            if (padre.getIzquierda() == null) {
                padre.setIzquierda(new NodoCadena(dato));
            } else {
                this.insertar(padre.getIzquierda(), dato);
            }
        }
    }
    //METODO PRINCIPAL BORRAR NODOS
    public void EliminarNodo(String nombre){
        
        if (raiz.getDato() == null) {
            System.out.println("No existe datos para eliminar ");
        }else{
             this.eliminar(this.raiz, nombre);
        }
        
    }
    
    // MÉTODO PARA ELIMINAR SI EXISTE (RECURSIVO) 
    private NodoCadena eliminar(NodoCadena nodo, String datoBorrar) {
        if (nodo == null) {
            return null;
        }
        if (datoBorrar.compareToIgnoreCase(nodo.getDato()) > 0) {
            nodo.setDerecha(eliminar(nodo.getDerecha(), datoBorrar));

        } else if (datoBorrar.compareToIgnoreCase(nodo.getDato()) < 0) {
            nodo.setIzquierda(eliminar(nodo.getIzquierda(), datoBorrar));

        } else if (nodo.getIzquierda() == null && nodo.getDerecha() == null) {
            nodo = null;
        
        } else if (nodo.getDerecha() != null) {
            nodo.setDato(sucesor(nodo.getDerecha()));
            nodo.setDerecha(eliminar(nodo.getDerecha(), nodo.getDato()));
        
        } else {
            nodo.setDato(predecesor(nodo.getIzquierda()));
            nodo.setIzquierda(eliminar(nodo.getIzquierda(), nodo.getDato()));
        }
        
        return nodo;

    }

    // 1ER.MÉTODO AUXILIAR PARA ELIMINAR (recursivo)
    private String sucesor(NodoCadena nodo) {
        if (nodo.getIzquierda() == null) {
            return nodo.getDato();
        }
        return sucesor(nodo.getIzquierda()) + "";
    }

    // 2DO.MÉTODO AUXILIAR PARA ELIMINAR (recursivo)
    private String predecesor(NodoCadena nodo) {
        if (nodo.getDerecha() == null) {
            return nodo.getDato();
        }
        return predecesor(nodo.getDerecha()) + "";
    }

    private void preorden(NodoCadena n) {
        if (n != null) {
            n.imprimirDato();
            preorden(n.getIzquierda());
            preorden(n.getDerecha());
        }
    }

    private void inorden(NodoCadena n) {
        if (n != null) {
            inorden(n.getIzquierda());
            n.imprimirDato();
            inorden(n.getDerecha());
        }
    }

    private void postorden(NodoCadena n) {
        if (n != null) {
            postorden(n.getIzquierda());
            postorden(n.getDerecha());
            n.imprimirDato();
        }
    }

    public void preorden() {
        this.preorden(this.raiz);
    }

    public void inorden() {
        this.inorden(this.raiz);
    }

    public void postorden() {
        this.postorden(this.raiz);
    }
}
