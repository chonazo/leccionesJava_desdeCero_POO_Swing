
package parametrosyargumentos;

import java.util.Scanner;

public class Edad {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        //para usar los parametros de un metodo de una clase, al la clase main debemos definir variables de su mismo tipo
        //para pasarles valores, lo mas recomendable es nombrarlas de igual modo que los parametros para no confundirnos 
        int edad;
        String nombre;
        float altura;
         
        System.out.print("Ingrese su nombre: ");
        nombre = teclado.next();
        
        System.out.print("Ingrese su edad: ");
        edad = teclado.nextInt();
        
        System.out.print("Ingrese su altura: ");
        altura = teclado.nextFloat();
        
        Persona persona = new Persona();
        persona.comprobarEdad(nombre, edad, altura);
        
    }
    
}
