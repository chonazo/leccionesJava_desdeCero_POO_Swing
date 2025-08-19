
package abstraccion;

public class Ejecutar {

    public static void main(String[] args) {
        
        //En Abstraccion llamamos a la clase que queremos hacer instacia y la definimos como objeto del tipo clase hija 
        
        JugadorFutbol objetoF  = new JugadorFutbol("CR7", 15);
        objetoF.jugar();
        
        System.out.println("");
        
        JugadorBasquet objetoB = new JugadorBasquet("SHAQUi", 40);
        objetoB.jugar();
                
    }
    
}
