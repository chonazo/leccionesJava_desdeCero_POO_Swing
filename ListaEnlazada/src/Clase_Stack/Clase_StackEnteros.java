package Clase_Stack;

import java.util.Scanner;
import java.util.Stack;

public class Clase_StackEnteros {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Stack<Integer> pila = new Stack<>();
        pila.push(3);
        pila.push(2);
        pila.push(1);

        System.out.println("El ultimo numero ingresado es: " + pila.peek());
        System.out.println("");
        while (!pila.isEmpty()) {

            System.out.println("[ " + pila.pop() + " ]");//desapilar
        }

    }

}
