package metodoconstructor;

import java.util.Scanner;

public class Arreglo {

    int arreglo[];
    

    //no se define el valor de nElementos que es el tamaño de arreglo en el metodo constructor
    //por que el parametro debe recibir datos desde la clase main con una variable. Al declararse nElemento como parametro
    //si o si desde la clase main debe recibir un datos desde una variable, al ser llamado el objeto este ya estara definido.
    
    public Arreglo(int nElemento) {
        Scanner teclado = new Scanner(System.in);
        arreglo = new int[nElemento];//en metodo constructor definimos que el tamaño del arreglo va ser el parametro nElementos
        //iniciamos el for para llenar el arreglo de datos que el usuario va ingresar
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print("Digite un valor en la pocicion [" + i + "] :");
            arreglo[i]= teclado.nextInt();
        }

    }
    //imprimimos el arreglo
    public void Imprimir() {
        System.out.println("");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print("{" + arreglo[i] + "]");

        }

    }

}
