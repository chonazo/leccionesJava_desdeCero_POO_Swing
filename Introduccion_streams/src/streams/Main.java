package streams;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Main {

    Random random = new Random();

    public Main() {

        /* List<String> nombres = new ArrayList<>(List.of("Manolo", "Pedro", "Baldomero"));
        // 1.- Funcion generadora del stream (estoy generando un stream a partir de una fuente generadora de datos)
        List<String>resultado = nombres.stream()
                //2.- Ejerzo 1 o mas operaciones intermedia 
                .filter(nombre -> nombre.contains("P"))//filtarmos los nombres que empiesen con P
                //3.- Operacion terminal 
                .collect(Collectors.toList()); //los recolectamos en una lista
        System.out.println(resultado);*/

 /* List<String> nombres = new ArrayList<>(List.of("Manolo", "Pedro", "Baldomero"));
        List<String> resultado = nombres.stream() 
                .limit(1)//solicitamos solo un elemento de la lista con el limit
                .collect(Collectors.toList());
        System.out.println(resultado);*/
 
 
 
 /* List<String> nombres = Arrays.asList("Manolo", "Pedro", "Baldomero");
                List<String>resultado = nombres.stream()
                        .limit(2)//solicitamos solo 2 elemento de la lista con el limit
                        .collect(Collectors.toList());
                System.out.println(resultado); */
        
 
 /*List<String> resultado = Stream.of("Manolo", "Pedro", "Baldomero")
                .limit(1)
                .collect(Collectors.toList());
        System.out.println(resultado);*/
 
    /*Generadores infinitas
 
 List<Integer> resultado = Stream.generate(()->{
       int next = random.nextInt(10);
       System.out.println("Se ha generado el: " + next);
       return next;
    })      .limit(3)
            .collect(Collectors.toList());
        System.out.println(resultado);*/
        
        /*List<Integer> resultado = Stream.iterate(1, valor -> valor *5)
                .limit(3)
                .collect(Collectors.toList());
        System.out.println(resultado);*/
       
       /* //con un valor inicial resivido (1), mientras ese valor sea menopr a 1000, multiplicamos ese valor por 5
        List<Integer> resultado = Stream.iterate(1, valor -> valor < 1000, valor -> valor*5)
                .collect(Collectors.toList());
        System.out.println(resultado);*/
       
       /*List<Integer> resultado = random.ints(5,0,10)
               .boxed().collect(Collectors.toList());
        System.out.println(resultado);*/
       
            List<Integer> resultado = IntStream.range(1,11)
               .boxed().collect(Collectors.toList());
        System.out.println(resultado);    
       
    }

    public static void main(String[] args) {
        new Main();
    }

    private int randomInt() {
        return random.nextInt(10);
    }

}
 