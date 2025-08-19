package CrearListaDeNumeros;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Collectors;

public class TesLambda {

    public static void main(String[] args) {
        /* //Forma tradicional
        for (Integer numero : Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)) {
            System.out.println(numero + " ");
        }
        System.out.println("");
        //Imprimir lista con expresiones Lambda
        // Arrays.asList(1,2,3,4,5,6,7,8,9,10).forEach(n -> System.out.print(n +" "));
        Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10).forEach(System.out::println);
        System.out.println("");
        Arrays.asList("A", "B", "C", "D").forEach(System.out::println);*/
        
        /* Forma Imperativa
        ArrayList<Integer> menorLista = new ArrayList<>();
        //filtrar los numeros mayores que 5 y añadirlos a la lista menor

        for (Integer numero : Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)) {
            if (numero > 5) {
                menorLista.add(numero);
            }

        }

        for (Integer valor : menorLista) {
            System.out.println(valor);
        }*/
        
        //Expresiones Lambda
        ArrayList<Integer> mayores = (ArrayList<Integer>) Arrays
                .asList(1,2,3,4,5,6,7,8,9,10)
                .stream()//covertimos a stream los elementos para tener nuestro flujo
                .filter(x -> x>5)//filtramos los numeros mayores a 5
                //collect agrega los elementos filtrados en un nuevo arreglo
                //.collect(Collectors.toCollection( () -> new ArrayList<Integer>()));
                .collect(Collectors.toList());
        mayores.forEach(e -> System.out.println(e));
    }

}
