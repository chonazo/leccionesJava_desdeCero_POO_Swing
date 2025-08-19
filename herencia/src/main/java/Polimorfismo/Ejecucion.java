package Polimorfismo;

public class Ejecucion {

    public static void main(String[] args) {
       
        //En polimorfismo llamamos a la clase principal pero definimos un objeto de tipo clase hija 
        Animal perro = new Perro("Rocky", 4, 2);
        perro.realizarSonido();
        
        System.out.println("");

        Animal gato = new Gato("nino", 3, 1);
        gato.realizarSonido();
    }

}
