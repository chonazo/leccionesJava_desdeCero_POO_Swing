package NuestraPropiaPila;

import java.util.Stack;

public class EjecutarPila {

    public static void main(String[] args) {
        /*Con el generico T podemos definir datos de cualquier tipo  
        String, Integer, Double, Float
        en este caso usaremos Integer*/
        PilaDinamica<Integer> pilaDinamica = new PilaDinamica<>();
        pilaDinamica.push(5);
        pilaDinamica.push(10);
        pilaDinamica.push(15);
        pilaDinamica.push(20);

        System.out.println("El top es: " + pilaDinamica.top());

        int elemento = pilaDinamica.pop();
        System.out.println("Se ha eliminado: " + elemento);

        System.out.println("El tamaño es: " + pilaDinamica.size());

        System.out.println(pilaDinamica);

        System.out.println("****************************************************************");

        Stack<Integer> pilaStack = new Stack<>();

        System.out.println("¿La pila esta vacia? (Inicio) " + pilaStack.empty());

        pilaStack.push(5);
        pilaStack.push(10);
        pilaStack.push(15);
        pilaStack.push(20);

        System.out.println("¿La pila esta vacia? (Despues de agregar) " + pilaStack.empty());

        System.out.println("El tamaño ahora es de " + pilaStack.size());

        System.out.println("El top es " + pilaStack.peek());

        int elemento2 = pilaStack.pop();

        System.out.println("He sacado el numero " + elemento2);
        System.out.println("El tamaño ahora es de " + pilaStack.size());

        System.out.println("El top es " + pilaStack.peek());

        System.out.println(pilaStack);

    }

}
