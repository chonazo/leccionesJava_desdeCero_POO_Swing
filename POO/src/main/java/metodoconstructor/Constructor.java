
package metodoconstructor;

import java.util.Scanner;

public class Constructor {

    public static void main(String[] args) {
      Scanner teclado = new Scanner(System.in);
       //se define la variable del metodo main que le dara valor al parametro nElemntos en la clase Arreglos
        int nElemento;
        
        System.out.print("Digite el tamaño del arreglo: ");
        nElemento = teclado.nextInt();
       
        //aunque establescamos el tamaño del arreglo en valor 10 sin pedir que el usuario lo defina 
       //el parametro del metodo constructor nElemento va recibir un valor 10 
       
        Arreglo arreglo = new Arreglo(nElemento);//la variable ya es definido automaticamente 
        arreglo.Imprimir();//impriimos el arreglo 
        
    }
    
}
