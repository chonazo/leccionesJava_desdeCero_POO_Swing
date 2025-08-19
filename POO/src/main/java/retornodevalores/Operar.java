package retornodevalores;

import java.util.Scanner;

public class Operar {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        //creamos variables con el mismo tipo y el mismo nombre que los parametros del 
        //metodo CalcularMayor y CalcularMenor para ingresar valores o datos
        int a, b, c;
        //pedimos que ingresen los datos
        System.out.print("Ingresar el primer numero: ");
        a = teclado.nextInt();

        System.out.print("Ingresar el segundo numero: ");
        b = teclado.nextInt();

        System.out.print("Ingresar el tercer numero: ");
        c = teclado.nextInt();
        //creamos el objeto numero parallamar a la clase Numeros
        Numeros numero = new Numeros();
        //para imprimir los valores retornados de la clase Numeros y sus metodos creamos una variable
        int mayor = numero.CalcularMayor(a, b, c);
        int menor = numero.CalcularMenor(a, b, c);
        //imprimimos las variables que contiene nuestro objeto que nos retorna el valor
        System.out.println("El mayor numero de los ingresados es: " + mayor);
        System.out.println("El menor numero de los ingresados es: " + menor);

    }

}
