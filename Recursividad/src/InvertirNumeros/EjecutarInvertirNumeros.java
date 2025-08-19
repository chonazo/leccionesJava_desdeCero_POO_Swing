
package InvertirNumeros;

import java.util.Scanner;

public class EjecutarInvertirNumeros {

    public static void main(String[] args) {
       
        Scanner teclado = new Scanner(System.in);
        int numero, inv = 0;
       
        Numeros invertir = new Numeros();
        
        System.out.print("Ingrese numero a invertor: ");
        numero = teclado.nextInt();
        
        int res = invertir.invertirNumero(numero, inv);
        System.out.println("El numero invertodo es: " + res);
        
    }
}
