package creaciondeclases;

public class Ejecucion {

    public static void main(String[] args) {
        //creamos el ojeto y la instancia
        Lavadora lavadora = new Lavadora();
        //para poder usar estos atributos de una clase e imprimir estos en la clase main, 
        //tenemos que guardarlos en una variable con su tipo dentro de la clase main
        
        //guardamos en una variables los atributos y le damos valor para imprimir
        int numeroDeSerie = lavadora.numeroDeSerie = 123;
        String marca = lavadora.marca = "Samsung";
        String modelo = lavadora.modelo = "avanzado";
        float precio = lavadora.precio = 450.55f;
        String color = lavadora.color = "negro";

        System.out.println("El numero de serie de la lavadora es : " + numeroDeSerie);
        System.out.println("La marca de la lavadora es : " + marca);
        System.out.println("El modelo de la lavadora es : " + modelo);
        System.out.println("El precio de la lavadora es : " + precio);
        System.out.println("El color de la lavadora es : " + color);
    }

}
