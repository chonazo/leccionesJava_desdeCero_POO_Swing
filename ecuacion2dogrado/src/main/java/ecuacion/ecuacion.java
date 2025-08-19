package ecuacion;

import java.util.Scanner;

public class ecuacion {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        //variables para los taributos de la clase Raices que inicializan con el metodo contructor 
        double a, b, c;
        //craemos una variable de tipo boolean para nuestro bucle
        boolean continuar = true;
        //variable para saber si el usuario va continuar con la operacion
        String respuesta;
        //variable tipo Raices esto es lo mismo que hacer un objeto Raices raiz = new Raices(a, b, c); 
        // solo que primero lo definimos como variable que es de tipo de la clase Raices
        Raices raiz;
        //variable para contar
        int contador = 0;

        //mientras la variable continaur de tipo boolean de true va seguir el metodo
        for (int i = 0; continuar; i++) {

            System.out.print("ingrese el primer numero para hayar la ecuacion de segundo grado: ");
            a = teclado.nextDouble();

            System.out.print("ingrese el segundo numero para hayar la ecuacion de segundo grado: ");
            b = teclado.nextDouble();

            System.out.print("ingrese el tercer numero para hayar la ecuacion de segundo grado: ");
            c = teclado.nextDouble();
            
            //aqui raiz si lo definimos como objeto, seria lo mismo hacer Raices raiz = new Raices(a, b, c);
            raiz = new Raices(a, b, c);
            raiz.calcular();

            System.out.println("");

            System.out.print("Desea continuar con la operacion: ");
            respuesta = teclado.next();

            if (respuesta.equalsIgnoreCase("si")) {
                contador++;
                continuar = true;
            } else {
                contador++;
                continuar = false;
                System.out.println("Las veces que realisaste la operacion es: " + contador);
            }
        }

    }

}
