package herencia;

public class Ejecutar {

    public static void main(String[] args) {
        //En herencia llamamos a la clase que queremos hacer instacia y la definimos como objeto del tipo clase hija 
        Nutria nutria = new Nutria("yan", 1234, 6);
        nutria.comer();
        
        System.out.println("");
        
        Perro perro = new Perro("rocky", 1, 8);
        perro.comer();
    }

}
