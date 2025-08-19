package MétodoReduceStreams;

import java.util.Random;
import java.util.stream.Collector;
import java.util.stream.Stream;

public class Main {

    Random random = new Random();

    public Main() {

     
       /*Stream.of(1,2,3)
               .filter(valor -> valor > 5)
              // .reduce((acumulador,valor) -> acumulador * valor) //metodo reduce sin identidad
               .ifPresentOrElse(System.out::println, 
                       ()-> System.out.println("No hay elementos para mostrar"));*/
       
       /*Integer result = Stream.of(2,3,4)
               .filter(valor -> valor > 5)
               .reduce(1,(acumulador,valor) -> acumulador * valor);
        System.out.println(result);*/
       
       Integer result = Stream.of(
               new Student("manolo", 20), 
               new Student("Baldomero", 30),
               new Student("German", 40)
       )//.reduce(0, (acumulador, student) -> acumulador + student.getAge(),(parcial1,parcial2)-> parcial1 + parcial2);
               .reduce(0, (acumulador, student) -> acumulador + student.getAge(),Integer::sum);
        System.out.println(result);
               
               
        
        
                
        
    }

    public static void main(String[] args) {
        new Main();
    }

    private int randomInt() {
        return random.nextInt(10);
    }

}
 