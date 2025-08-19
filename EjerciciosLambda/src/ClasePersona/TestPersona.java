package ClasePersona;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TestPersona {

    public static void main(String[] args) {

        Persona p1 = new Persona(1, "Mati", LocalDate.of(1991, 1, 21));
        Persona p2 = new Persona(2, "Cornelio", LocalDate.of(1990, 2, 21));
        Persona p3 = new Persona(3, "Jaime", LocalDate.of(1980, 6, 23));
        Persona p4 = new Persona(4, "Dukei", LocalDate.of(2019, 5, 15));
        Persona p5 = new Persona(5, "Antoni", LocalDate.of(2015, 1, 4));

        List<Persona> persona = Arrays.asList(p1, p2, p3, p4, p5);


        /*System.out.println("Imprimir listado Imperativo");
        
        for (int i = 0; i < persona.size(); i++) {
            System.out.println(persona.get(i));
        }
        
        System.out.println("\n**************************************************");
        for (int i = 0; i < producto.size(); i++) {
            System.out.println(producto.get(i));
        }
        System.out.println("\n**************************************************");
        
        System.out.println("\nImprimir listado ForEach");
        for(Persona p: persona){
            System.out.println(p);
        }
        System.out.println("\n**************************************************");
        for(Producto pr: producto){
            System.out.println(pr);
        }
        System.out.println("\n**************************************************");
        
        System.out.println("\nExpresion Lambda");
        persona.forEach(x -> System.out.println(x));
        
        System.out.println("\n**************************************************");
        producto.forEach(x -> System.out.println(x));
        
        System.out.println("\n**************************************************");
        System.out.println("\nInterfaz Filter, imprimnir mayores de 18 anios");
        List<Persona> filtrados = persona.stream()
                .filter(p -> App.getAge(p.getBirthDate()) >= 18)
                .collect(Collectors.toList());
        filtrados.forEach(System.out::println);
        System.out.println("\n**************************************************");

        System.out.println("\nCalcular edad");
        List<Integer> edad = persona.stream()
                .map(p -> App.getAge(p.getBirthDate()))
                .collect(Collectors.toList());
        edad.forEach(System.out::println);
        System.out.println("\n**************************************************");
        
        System.out.println("\nCalcular edad de los que son mayores a 40 anios");
        List<Integer> edadMayores = persona.stream()
                .filter(p -> App.getAge(p.getBirthDate()) >= 40)
                .map(p -> App.getAge(p.getBirthDate()))
                .collect(Collectors.toList());
        edadMayores.forEach(System.out::println);
        System.out.println("\n**************************************************");
        
        System.out.println("\nConcatenar palabras");
        Function<String, String> funtion = name -> "Paraguay " + name; 
        List<String> nombre = persona.stream()
                .map(Persona::getName)
                .map(funtion)
                .collect(Collectors.toList());
        nombre.forEach(System.out::println);
        System.out.println("\n**************************************************");
        
        System.out.println("Ordenar alfabeticamente");
        Comparator<Persona> nombreAsc = (Persona x1,Persona x2) -> x1.getName().compareTo(x2.getName());
        List<Persona> ordenarAZ = persona.stream()
                //.sorted((x1, x2) -> x1.getName().compareTo(x2.getName()))
                .sorted(nombreAsc)
                .collect(Collectors.toList());
        ordenarAZ.forEach(System.out::println);
        System.out.println("\n**************************************************");
        
        System.out.println("Ordenar por edad");
         
        List<Persona> ordenarEdad = persona.stream()
                .sorted((x1, x2) -> x1.getBirthDate().compareTo(x2.getBirthDate()))
                .collect(Collectors.toList());
        ordenarEdad.forEach(System.out::println);
        System.out.println("\n**************************************************");
        
        System.out.println("Saber si hay nombres de personas que empiesen con 'J'usar anyMatch");
        Predicate<Persona> usoPred = x -> x.getName().startsWith("J");
        //anyMatch no evalua todo el stream termina en la coincidencia
        boolean evalua = persona.stream()
                .anyMatch(usoPred);
        if(evalua == true) System.out.println("Existe"); else System.out.println("No existe");
        System.out.println("\n**************************************************");
        
        System.out.println("Saber si hay nombres de personas que empiesen con 'J' usar allMatch");
        //allMatch  evalua todo el stream bajo la condicion
        boolean evalua2 = persona.stream()
                .allMatch(p -> p.getName().startsWith("J"));
        if(evalua2 == true) System.out.println("Todos los nombres empiesan J"); 
        else System.out.println("No todos los nombres empiesan con J");
        System.out.println("\n**************************************************");
        
        System.out.println("Saber si hay ninguno de losnombres de personas coincidan con 'J' usar noneMatch");
        //noneMatch  evalua todo el stream bajo la condicion que ninguno coincida con el dato dado
        boolean evalua3 = persona.stream()
                .noneMatch(p -> p.getName().startsWith("J"));
        if(evalua2 == true) System.out.println("no todos los nombres coinciden con J"); 
        else System.out.println("hay nombres que coinciden con J");
        System.out.println("\n**************************************************");*/
        System.out.println("Imprimir listado a partir del item 3 en adelante");
        List<Persona> imprimir = persona.stream()
                .skip(2)
                .collect(Collectors.toList());
        imprimir.forEach(System.out::println);
        System.out.println("\n**************************************************");

        System.out.println("Imprimir los 3 primeros elemnto");

        List<Persona> imprimir2 = persona.stream()
                .limit(3)
                .collect(Collectors.toList());
        imprimir2.forEach(System.out::println);
        System.out.println("\n**************************************************");

        System.out.println("Imprimir items 4to y 5to");
        int pageNumber = 1; //que voy a imprimir 
        int pageSize = 3; // cuantos quiero imprimir
        List<Persona> imprimir3 = persona.stream()
                //.skip(pageNumber * pageSize)//apartir de donde voy a imprimir 
               // .limit(pageSize)//cuantos elementos 
                .skip(3)
                .limit(2)
                .collect(Collectors.toList());
        imprimir3.forEach(System.out::println);

    }

}
