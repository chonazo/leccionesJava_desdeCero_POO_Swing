
package Producto_ClaseStack;

import java.util.Scanner;
import java.util.Stack;

public class Ejecutar {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        Stack<Producto> p = new Stack<>();
        
        Producto pro;
        
        System.out.print("Ingrese la cantidad de producto para ingresar: ");
        int cant = sc.nextInt();
        
        int k = 0;
        for (int i = 0; i < cant; i++) {
            System.out.println("Ingrese el nombre, codigo y cantidad de stock para el producto numero " + (k+1));
            pro = new Producto(sc.next(), sc.nextInt(), sc.nextInt());
            p.push(pro);
            k++;
        }
        System.out.println("\nProductos cargados");
        System.out.println("**********************");
        while(! p.isEmpty()){
           int auxiliar;
           pro = p.pop();
           
           auxiliar = pro.getStock();
           
           if(auxiliar < 10){
               System.out.println(pro.toString());
           }
            
        }
        System.out.println("fin del listado");
        System.out.println("**********************");
    }
    
}
