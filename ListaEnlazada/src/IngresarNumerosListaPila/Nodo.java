/* La clase nodo es la que va ayudar a nuestro programa a crear nuevos nodos cada 
ves que el usuarios quiere ingresar un nuevo valor
 */
package IngresarNumerosListaPila;

import ListaTipoPila.*;

public class Nodo {

    //cada nodo va contener dos campos 
    //el primero va contener la informacion
    int informacion;
    //luego debe contener un apuntador para el sgte nodo
    Nodo siguiente;

    /*Ahora vamos a crear un constructor, este constructor nos va ayudar
    a guardar lo que contiene cada nodo cada ves que un usuario va guardar 
    un valor, nosotros lo vamos a recibir atravez de este constructor y esto
    lo vamos a lograr gracias a una parametro llamado valor de tipo entero*/
    public Nodo(int valor) {
        //en informacion vamos a guardar el valor que le usuario a ingresado
        informacion = valor;

        //el apuntador de inicio va tener un valor nulo
        siguiente = null;

    }

}
