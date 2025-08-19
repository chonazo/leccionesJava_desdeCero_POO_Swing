
package ListaEnlazadaTipoCola;

import ListaEnlasada_crear.Nodo;
import javax.swing.JOptionPane;

public class Cola {
    NodoCola inicio, fin;
    int tama;

    public Cola() {
        
        inicio = null;
        fin = null;
        tama = 0;
       
    }
    
    //Saber si esta vacia la lista cola
    public boolean estaVacia(){
        return inicio == null;//si esta vacia lansa un true
    }
    
    //Metodo para insertar elementos
    public void insertar(int ele){
        NodoCola nuevo = new NodoCola(ele);
        
        if(estaVacia()){
            inicio = nuevo;
        }else{
            fin.siguiente = nuevo;
        }
        fin = nuevo;
        tama ++;//contador
    }
    
    //Metodo para eliminar elemento de la lista cola
    public int eliminar(){
        int aux = inicio.dato;
        inicio=inicio.siguiente;
        tama--;
        return aux;
    }
    
    //Metodo para saber que elemento esta al inicio de la cola
    public int inicioCola(){
        return inicio.dato;
    }
    
    public int tamañoCola(){
        return tama;
    }
    public void imprimir(){
        NodoCola reco = inicio;
        while(reco != null){
            System.out.print("[ " + reco.dato + " ]");
            reco=reco.siguiente;
        }
        System.out.println("");
    }
}
