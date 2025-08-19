package ClaseProductor;

import ClasePersona.*;
import java.util.Arrays;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class TestProducto {

    public static void main(String[] args) {
        Producto pr1 = new Producto(1, "Puchero", 15.0);
        Producto pr2 = new Producto(2, "Lomito", 25.50);
        Producto pr3 = new Producto(3, "Tallarin", 35.50);
        Producto pr4 = new Producto(4, "Sopa", 15.0);
        Producto pr5 = new Producto(5, "Puchero", 18.0);

        List<Producto> producto = Arrays.asList(pr1, pr2, pr3, pr4, pr5);
        System.out.println("Imprimir productos cuyos precios sean mayor a 20 y agrupados usar groupingBy\n");
        Map<String, List<Producto>> collect1 = producto.stream()
                .filter(p -> p.getPrecio() > 20)
                .collect(Collectors.groupingBy(Producto::getName));
        System.out.println(collect1);
        System.out.println("\n*******************************************************************************");
        
        System.out.println("Imprimir el numero de productos que haya agrupados por nombre y cuantos hay cada uno \n");
        Map<String, Long> collect2 = producto.stream()
                .collect(Collectors.groupingBy(Producto::getName, Collectors.counting()));
        System.out.println(collect2);
        System.out.println("\n*******************************************************************************");
        
        System.out.println("Agrupar por nombre y sumar  \n");
        Map<String, Double> collect3 = producto.stream()
                .collect(Collectors.groupingBy(Producto::getName, 
                        Collectors.summingDouble(Producto::getPrecio)));
        System.out.println(collect3);
        System.out.println("\n*******************************************************************************");
        
        System.out.println("obtener suma y resumen\n");
        DoubleSummaryStatistics Statistics = producto.stream()
                .collect(Collectors.summarizingDouble(Producto::getPrecio));
        System.out.println(Statistics);
        //System.out.println(Statistics.getSum());
        System.out.println("\n*******************************************************************************");
        
        System.out.println("Reduce");
        Optional<Double> suma = producto.stream()
                .map(Producto::getPrecio)
                .reduce((a, b) -> Double.sum(a, b));
        System.out.println("La suma total es : " + suma.get());
                
    }

    
    
    
    
    
    
}
