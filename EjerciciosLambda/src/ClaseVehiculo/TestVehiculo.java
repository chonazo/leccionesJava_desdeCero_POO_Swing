package ClaseVehiculo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TestVehiculo {

    public static void main(String[] args) {
        List<Vehiculo> vehiculos = new ArrayList<>();
        vehiculos.add(new Vehiculo("111AAA", Modelo.BMW, 10000));
        vehiculos.add(new Vehiculo("222BBB", Modelo.AUDI, 20000));
        vehiculos.add(new Vehiculo("333CCC", Modelo.OPEL, 30000));
        vehiculos.add(new Vehiculo("444DDD", Modelo.BMW, 100000));
        vehiculos.add(new Vehiculo("555EEE", Modelo.AUDI, 200000));
        vehiculos.add(new Vehiculo("666FFF", Modelo.OPEL, 300000));
        vehiculos.add(new Vehiculo("777GGG", Modelo.CITROEN, 0));
        vehiculos.add(new Vehiculo("7282877GGG", Modelo.AUDI, 90000));

        //listar los kilometros de cada vehiculo y multiplicarlo por 2
        System.out.println("Listados de kilometros multiplocados x 2 ");
        List<Integer> resultado = vehiculos.stream()
                .map(v -> v.getKilometro() * 2)
                .collect(Collectors.toList());
        //resultado.forEach(System.out::println);
        resultado.forEach(x -> System.out.println(x +"km"));
        
        System.out.println("");
        System.out.println("Listados de kilometros");
         List<Integer> resultadoKilometros = vehiculos.stream()
                 .map(Vehiculo::getKilometro)
                 .collect(Collectors.toList());
         resultadoKilometros.forEach(System.out::println);
         
         System.out.println("");
         System.out.println("Listar solo los vehiculos marca AUDI");
         List<Vehiculo> vehiculoAudi = vehiculos.stream()
                 .filter(v -> v.getModelo().equals(Modelo.AUDI))
                 .collect(Collectors.toList());
         vehiculoAudi.forEach(System.out::println);
         
         System.out.println("");
         System.out.println("Ordenar los vehiculos por kilometraje");
         List<Vehiculo> vehiculoOrdenados = vehiculos.stream()
                 .sorted((v1,v2) -> Integer.compare(v1.getKilometro(), v2.getKilometro()))
                 .collect(Collectors.toList());
         vehiculoOrdenados.forEach(System.out::println);
         
         System.out.println("");
         System.out.println("Ordenar los vehiculos sin repetirse");
         List<Modelo> vehiculoDistinct = vehiculos.stream()
                 .map(Vehiculo::getModelo)
                 .distinct()
                 .collect(Collectors.toList());
         vehiculoDistinct.forEach(System.out::println);
          
         System.out.println("");
         System.out.println("Listar vehiculos con 20mil km");
         List<String> resultadoPeek = vehiculos.stream()
                 .filter(v -> v.getKilometro() > 20000)
                 .peek(v -> System.out.println(v))
                 .map(Vehiculo::getMatricula)
                 .peek(v -> System.out.println(v))
                 .collect(Collectors.toList());
          resultadoPeek.forEach(System.out::println);
          
         System.out.println("");
         System.out.println("Agruparvehiculos por modelo");
         Map<Modelo, List<Vehiculo>> groupByModelo = vehiculos.stream()
                 .collect(Collectors.groupingBy(Vehiculo::getModelo));
         
           groupByModelo.forEach((K,V) ->{
               System.out.println("");
               System.out.println("Modelo : "+K);
               V.forEach(System.out::println);
           });
         
         
         System.out.println("");
         System.out.println("Sumar los kilometros de los vehiculos");
         Integer resultadoSumaKilometros = vehiculos.stream()
                 .map(v -> v.getKilometro())
                 .reduce(0, Integer::sum);
         System.out.println(resultadoSumaKilometros);
         
         System.out.println("");
         System.out.println("Listar 2 vehiculos menores o iguales a 100000 km");
         vehiculos.stream()
                 .filter(v -> v.getKilometro() <= 100000)
                 .map(Vehiculo::getModelo)
                 .distinct()
                 .limit(2)
                 .forEach(obj -> System.out.println(obj + " "));
                
    }    

}
