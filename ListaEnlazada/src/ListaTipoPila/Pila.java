package ListaTipoPila;

public class Pila {

    Nodo raiz;

    public Pila() {
        raiz = null;//El primer nodo de la lista
    }

    public void insertar(int x) {
        Nodo nuevo;//declaramos una variable nuevo tipo nodo 
        //la variable nuevo sera la instancia de la clase Nodo()
        nuevo = new Nodo();
        /*hacemos nuevo llame a la variable info de la clase Nodo() que sera igual
       a la variable tipo integer x (Este nos servira para que el usuario ingrese valores)*/
        nuevo.info = x;

        if (raiz == null) {//Si la lista está vacía 
            /*Guardamos en el campo sig del nodo el valor null para indicar que no 
        hay otro nodo después de este*/
            nuevo.sig = null;
            raiz = nuevo; //hacemos que raiz apunte al nodo creado
            /*Ejemplo 
            si el usuario ingresa un valor int x = 5 y la lsita esta vacia quedara
            [5][]
             */

        } else {//en caso que no este vacio el puntero sig debe apuntar al primer nodo
            nuevo.sig = raiz;//raiz es el primer nodo de la lista
            raiz = nuevo; //creamos nodo nuevo

            /*Ejemplo si no esta vacio 
            
             priner valor ingresado [10][->] [5][] valor nuevo ingresado                             
             */
        }

    }

    //El objetivo del método extraer es retornar la información del primer nodo y además borrarlo de la lista.
    public int extraer() {
        if (raiz != null){//Si la lista no está vacía
        
            int informacion = raiz.info; //guardamos en a variable tipo int informacion, la información del primer nodo
            raiz = raiz.sig; //Avanzamos raiz al segundo nodo de la lista, ya que borraremos el primero.
            return informacion;//retornamos la informacion
       
        } /*En caso de estar vacía la pila retornamos el número entero máximo y lo tomamos 
        como código de error (es decir nunca debemos guardar el entero mayor en la pila)*/ 
        else {
            return Integer.MAX_VALUE;
        }
    }
    
    public void imprimir() {
        
        Nodo reco=raiz;//Definimos un puntero auxiliar reco y hacemos que apunte al primer nodo de la lista
        
        System.out.println("Listado de todos los elementos de la pila.");
        while (reco!=null) {//mientras haya datos no este vacio 
            System.out.print(reco.info+"-");
            reco=reco.sig; //hacemos que reco avance al sgte nodo 
           /*Ejemplo
            [10][reco ->][5][reco ->] [8][*] (* = reco) Ahora sí reco apunta a null y ha llegado el final de la lista 
           */
            
        }
        System.out.println();
    }
    
    public void vacia() {
        if (raiz==null) {//si esta vacio imprimir
            System.out.println("Esta vacio");
        } else {//si no esta vacio imprimir
    	       System.out.println("Esta con datos");
        }
    }
    
    public int cantidad() {
        int cant=0;//contador
        Nodo reco=raiz; //auxiliar
        while (reco!=null) {//mintras que reco no este vacio
            cant++; //contar
            reco=reco.sig; //pasamos reco al sgte nodo segun el recorrido que haga ira al contador
        }
        return cant; 
    }
    
}
