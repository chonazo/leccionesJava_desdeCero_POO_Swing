package FiltradoStreams;

import java.util.Random;

public class Main {

    Random random = new Random();

    public Main() {

         /*   List<Integer> resultado = IntStream.range(1,11)
               .boxed().collect(Collectors.toList());
        System.out.println(resultado);  */
         
         /* Metodo distinct() este metodo no repite los metodos
         Stream.of(1,3,2,3,1)
                 .distinct()
                 .forEach(System.out::println); //se va imprimir 1,3,2 */ 
         
         /*El metodo filter()es mas generico, recibe un predicado y retorna un nuevo 
         stream que solo incorpora los elementos del stream original que cumplan el 
         predicado recibido(aquellos para los que la funcion suministrada retorne true)
         
         Stream.of(1,3,8,5,2)
                 .filter(n -> n<4)
                 .forEach(System.out::println);*/
         
        /*  metodo skip retorna un nuevo stream en el no se incluyen los primeros n
         elementos del stream original pero si se incluye el resto
         Stream.of(1,3,8,5,2)
                 .skip(2)
                 .forEach(System.out::println);*/
        
        /* dropWhile() segun el predicado que recibe retorna un stream el cual los 
        los elementos no cumplan con el predicado, una ves un elemento no cumpla con
        los requisitos del predicado en este caso 9, los demas elementos son incluidos 
        sin importar si cumplen o no con el predicado
        
        Stream.of(2,4,6,8,9,10,12)
                //aqui le pedimos que si los numeros son pares los deseche, cuando llega al
                9 que no es par imprmime el resto sin importar el predicado, este metodo
                no es un filtrado//
                 .dropWhile(n-> n % 2== 0)
                 .forEach(System.out::println);*/
        
        /* El metodo takeWhile() retorna un nuevo stream obtenido a partir de recorrer desde el
        principio el stream original comprobando que cada uno de los elementos de ellos si cumplen
        con el predicado o no, mientras los elementos cumplan el predicado se van incluyendo en el 
        stream, pero en cuanto se encuentra un elemento que no cumple el predicado se dejan de incluir
        en resto de elementos, incluso si cumnplen el predicado
        
        Stream.of(2,4,6,8,9,10,12)
                .takeWhile(n->n % 2==0)
                .forEach(System.out::println);*/
         
    }

    public static void main(String[] args) {
        new Main();
    }

    private int randomInt() {
        return random.nextInt(10);
    }

}
 