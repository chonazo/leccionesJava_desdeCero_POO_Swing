package ClasePeliculasFuncional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TestPeliculas {
    
    public static void main(String[] args) {
        
        List<Peliculas> peliculas = new ArrayList<>();
        peliculas.add(new Peliculas("El padrino", "Francis Ford", 1972));
        peliculas.add(new Peliculas("El mago de Oz", "Victor Fleming", 1939));
        peliculas.add(new Peliculas("Ciudadano Kane", "Orson Welles", 1941));
        peliculas.add(new Peliculas("Cadena perpetua", "Frank Darabont", 1994));
        peliculas.add(new Peliculas("Casablanca", "Michael Curtiz", 1942));
        peliculas.add(new Peliculas("E.T. el extraterrestre", "Steven Spielberg", 1982));
        peliculas.add(new Peliculas("Bolt", "Chris Williams", 2008));
        peliculas.add(new Peliculas("Enredados", "Nathan Greno", 2010));
        peliculas.add(new Peliculas("Tiburon", "Steven Spielberg", 1975));
        
        System.out.println("Optener un listados de peliculas estrenadas a partir del anio 2000");
        System.out.println("*************************************************************");
        List<Peliculas> estrenos = peliculas.stream()
                .filter(p -> p.getEstreno() >= 2000)
                .collect(Collectors.toList());
        estrenos.forEach(System.out::println);
        
        System.out.println("");
        System.out.println("Mostrar las peliculas de Steven Spielberg separados por coma");
        System.out.println("*************************************************************");
         
        String collect = peliculas.stream()
                .filter(v -> v.getDirector().equals("Steven Spielberg"))
                .distinct()
                .map(Peliculas::getTitulos)
                //.collect(Collectors.joining(", "));
                .collect(Collectors.joining(", ", "(", ")"));
        System.out.println(collect);
         
        
        
        System.out.println("");
        System.out.println("\nMostrar las nombres de las peliculas alfabeticamente");
        System.out.println("*************************************************************");
        List<Peliculas> ordenado = peliculas.stream()
                .sorted((s1,s2)-> s1.getTitulos().compareTo(s2.getTitulos()))
                .collect(Collectors.toList());
        ordenado.forEach(System.out::println);
        
        System.out.println("");
        System.out.println("\nMostrar el estreno mas reciente");
        System.out.println("*************************************************************");
       /* Optional<Peliculas> ultimoEstreno = peliculas.stream()
                .max((a1,a2)-> a1.getEstreno() - a2.getEstreno());
        System.out.println(ultimoEstreno);*/
        System.out.println(peliculas.stream().max((a1,a2)-> a1.getEstreno() - a2.getEstreno()));
                
    }
    
}
