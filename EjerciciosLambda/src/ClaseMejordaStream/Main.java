package ClaseMejordaStream;


import java.util.Comparator;
import java.util.Random;

public class Main {

    Random random = new Random();

    public Main() {
/*int result = random.ints(10, 1,11)//generamos numeros aleatorios del 1 al 10
        .boxed()//pasamos estos datos a String de Integer
        .filter(valor -> valor >= 5) //filtamor todos los elementos iguales o meyores a 5
        .sorted(Comparator.naturalOrder())//ordenamos los elementos
        .map(valor -> valor * valor)//transformamos elevando los elementos al cuadrado
        .map(Descripcion::new)//convertimos a descripcion
        .peek(System.out::println)//imprimimos las descripciones
        .map(Descripcion::getValue)//convertimos en string de integer
        .mapToInt(Integer::intValue)//convertimos en un IntStream para sumar
        .sum();//sumamos
        System.out.println(result);*/

/*int result = random.ints(10, 1,11)//generamos numeros aleatorios del 1 al 10
        .boxed()//pasamos estos datos a String de Integer
        .filter(valor -> valor >= 5) //filtamor todos los elementos iguales o meyores a 5
        .sorted(Comparator.naturalOrder())//ordenamos los elementos
        .map(valor -> valor * valor)//transformamos elevando los elementos al cuadrado
        .map(Descripcion::new)//convertimos a descripcion
        .peek(System.out::println)//imprimimos las descripciones
        .map(Descripcion::getValue)//convertimos en string de integer
        //.reduce(0, (acumulador, valor) -> acumulador + valor);//sumamos con reduce con metodo sobrecargado
        .reduce(0, Integer::sum);
        System.out.println(result);*/

random.ints(10, 1,11)//generamos numeros aleatorios del 1 al 10
        .boxed()//pasamos estos datos a String de Integer
        .filter(valor -> valor >= 5) //filtamor todos los elementos iguales o meyores a 5
        .sorted(Comparator.naturalOrder())//ordenamos los elementos
        .map(valor -> valor * valor)//transformamos elevando los elementos al cuadrado
        .map(Descripcion::new)//convertimos a descripcion
        //.peek(System.out::println)//imprimimos las descripciones
        .map(Descripcion::getValue)//convertimos en string de integer
        .forEach(valor -> System.out.print(valor +"\n "));
    }

    public static void main(String[] args) { new Main(); }
      
    private int randomInt() {return random.nextInt(10);}

    
    
    
    
    
    
    
    
    
}
 