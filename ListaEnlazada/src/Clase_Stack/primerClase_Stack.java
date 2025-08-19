package Clase_Stack;

import java.util.Scanner;
import java.util.Stack;

public class primerClase_Stack {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        Stack<String> pila = new Stack<>();

        System.out.println("Ingresa 5 palabras");

        for (int i = 0; i < 5; i++) {

            pila.push(teclado.next());

        }
        pila.pop();//borra el primer elemento ingresado
        /*
        ingresamos datos    como se imprime
        [hola]                  [pepe]
        [pepe]                  [hola]
        [papa]                 
        */
        
        System.out.println("\n******** Imprimiendo elemntos de la pila ********");
        System.out.println("*************************************************");

        while (!pila.isEmpty()) {//si la pila no esta vacia (empty())
            //pop() imprime desde el primer dato ingresado al ultimo
            System.out.println(pila.pop());//desapilar
        }

    }

}
