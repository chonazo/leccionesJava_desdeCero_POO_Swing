package ListaEnlasada_crear;

public class Lista {

    Nodo inicio, fin;//punteros para acceder al inicio y al final de la lista
    int cont = 0;

    public Lista() {

        inicio = null;
        fin = null;

    }

    public boolean estaVacia() {

        return inicio == null;//si esta vacio es true

    }

    //Metodo para agregar datos al inio de la lista
    public void agregandoAlInicio(String d) {

        cont++;//contador

        if (estaVacia()) {
            //instanciamos a la clase Nodo() en inicio y llamamos a su constructor o sea creamos un nodo

            /*Ejemplo
        [d]-> (la flecha es siguiente o sea la variable siguiente de la clase Nodo())
        si crearamos un nuevo nodo siguiente es ahora la flecha de [d1]-> el nuevo nodo,
        inicio contendria los datos de ese nuevo nodo ahora seria asi [d1]-> [d]-> null*/
            inicio = new Nodo(d, inicio);

            /*[d]->null ahora el dato cargado d es la variable inicio y  la variable 
        fin a la vez en la lista (si se cargo un solo dato)*/
            fin = inicio;

        } else {//si no esta vacia la lista, si ya existe datos 
            //creamos un nuevo nodo nuestra lista quedara asi [d1]->[d]->(null)
            inicio = new Nodo(d, inicio); //donde d1 ahora es inicio y su enlase -> es ahora (siguinete) 
            /*si cargamos otro dato mas quedara asi [d2]-> [d1]-> [d]->(null) inicio seria [d2] y 
            siguiente -> su enlase que apunta a [d1]-> la variable fin seria ahora [d]->*/
        }

    }

    public void agregandoAlFinal(String d) {
        cont++;//contador

        //si esta la lista lo que debemos hacer es llamar al constructor para agregar un nuevo elemento 
        if (estaVacia()) {
            //acordemonos que siguiente siempre apunta null
            /*llamamos a constructor de la clase nodo y como no hay nungun elemento creado
            entoces lo que hacemos en el if es si esta vacio creamos un nodo nuevo [d]-> */
            inicio = new Nodo(d);

            //Ahora que tenemos un nodo nuevo sera el inicio y el fin [d]->
            fin = inicio;

        } else {//si no esta vacia 
            /*como vamos a crear otro elemento nuevo que ira al final de la lsita, existiendo un elemento 
            previo en la lista este nuevo nodo debe ser siguiente de la clase Nodo() variable fin de la lista 
            ya que recordemos que siguiente siempre apunta a null, no sera inicio el que mueva sino siguiente 
            quedando de esta forma (inicio [d]->[d1]-> la variable fin)fin apunta siempre a null e inicio a otro nodo */
            fin.siguiente = new Nodo(d);

            /*el nuevo nodo que crearemos se guardara en la variable fin de la clase Lista() que apunta a siguiente 
            de la clase Nodo() quedaria de la sgte manera [d]->[d1]->[d2]-> null (fin - siguinte)*/
            fin = fin.siguiente;
        }

    }

    public int contador() {
        return cont;
    }

    public void mostrarLista() {
        /*creamos un Nodo axiliar que apunte a inicio para poder acceder al primer elemento 
        o (dato cargado) asi podremos acceder a los demas elementos*/
        Nodo aux = inicio;
        /*si la lista no esta vacia o sea (aux -> [d2]-> [d1]-> [d]->(null) o sea aux revisa
        el primer nodo y encuentra que inicio que es [d2]-> tiene datos, empiesa a recorrer*/
        while (aux != null) {//si no esta vacio el primer nodo que recorra toda la lista 
            //aux ahora es [d2]-> por lo tanto puede acceder a los demas elementos y lo podemos imprimir
            System.out.print("[ " + aux.dato + " ]->");//aux esta accediendo a los datos de la clase nodo
            //hacemos que aux acceda al sgte nodo hasta que el primero apunte a null y se termine el ciclo
            aux = aux.siguiente;
            /*aux ahora es [d1]-> y lo imprime pasa al sgte nodo y ahora aux es [d]-> null como el puntero
            de [d]-> no apunta a nada (null) se termina el ciclo ya que no cumple la condicion del ciclo while*/

        }
    }

    public String primerElemento() {
        return inicio.dato;//contiene el primer dato
    }

    public String ultimoElemento() {
        return fin.dato;//contine el ultimo dato
    }

    public boolean buscarDatos(String d) {
        //creamos un auxiliar para buscar el elemento que deseamos 
        Nodo aux = inicio;
        //creamos una variable local y lo inicializamos en false 
        boolean encontrado = false;

        while (encontrado != true && aux != null) {
            if (d.equalsIgnoreCase(aux.dato)) {
                encontrado = true;
            } else {
                /*si no lo ha encontrado en el primer nodo  al definir el auxiliar
                aux.siguiente le estamos diciendo que pase al sgte nodo para buscarlo*/
                aux = aux.siguiente;
            }
            if (encontrado == true) {
                break;//aqui rompemos el siclo si ya lo encontro que se detenga
            }
        }
        return encontrado;//debe retornarme si lo encontro o no 
    }
    
    public String EliminarElPrimerElemento(){
        
        String eliminado = inicio.dato;
        if(cont == 1){//apuntamos al primer elemnto si es que hay uno solo
            inicio = null; //lo vaciamos 
            fin=inicio; //vaciamos su apuntador al igularlo con inicio
        
        }else{//si hay mas de un elemento
            /*hacemos que inicio sea el sgte elemento o sea si tenemos tres elementos
            [a]->[b]->[c]-> inicio esta en [a]-> al poner inicio =inicio.siguiente;
            hacemos que inicio salte a [b]-> de esa forma inicio ya no es mas el elemento
            [a]-> sino el elemento [b]->*/
            
            inicio =inicio.siguiente;  
        }
        cont--;//actualizamos contador
        return eliminado;//nos retorna el elemento eliminado
    }
    
    public String EliminarElUltimoElemento(){
    /*para eliminar el ultimo elemnto sea eliminado no podemos hacer como el aterior
     lo que vamos hacer es que el penultimo elemento de la lista apunte a un null o
     se si tenemos [a]->[b]->[c]-> es el elemento [c]-> el que apunta a null, para 
     eliminarlo debemos hacer que [b]-> sea el que apunte a null*/
    
    String eliminado = fin.dato;
    Nodo aux = inicio;//apuntamos aux a inicio para recorrer la lista
   
    //mintras que el auxiliar no llegue al ultimo elemento, cuanod llega al penultimo se detiene
    while(aux.siguiente != fin){
        
        aux = aux.siguiente;// definimos aux como el puntero para recorrer la lista
        
    }
    cont--;//actualizamos contador
    /*cuando el recorrido del while llegue al penultimo elemento ([a]->[b]->[c]->)
    en este caso [b]-> este va apuntar a [c]-> que esta en la variable fin entonces 
    convertimos fin en en aux haciendo que [b]-> sea el ultimo elemento por lo tanto 
    [c]-> ya no enxiste ha sido borrado*/
      fin=aux;
    //antes de llegar al ultimo elemento hacemos que ese elemento apunte a null
      fin.siguiente = null;
    return eliminado;
    }
    
}
