package ClaseAlumnos;

import java.util.ArrayList;
import java.util.List;

public class TestAlumno {

    /*
    Listar todos los alumnos 
    Obtener a los alumnos cuyos nombre empieza con L u G
    Imprimir el numero de alumnos
    Imprimir el alumno con menor edad
    imprimir el alumno con mayor edad
    Encontrar el primer Alumno
    listar los alumnos en los que los nombres de los cursos (lenguajes) que terminan en t
    listar los alumnos que tienen un curso en el que el nombre continen la A
    listar a los alumnos que le tamaño de su nombre en mayor a 10 caracteres
    
    Para resolver este ejercicio haremos uso de los siguientes métodos del API Stream : 
    filter()
    forEach()
    count()
    min()
    max()
    findFirst()
    también haremos uso de los métodos de referencia 
     */
    public static void main(String[] args) {
        List<Alumno> listaAlumnos = new ArrayList<>();
        
        listaAlumnos.add(new Alumno(1, "1234641", "Adrián", "ccp1", "matematicas", 25, 11));
        listaAlumnos.add(new Alumno(2, "1234642", "Felipe", "ccp2", "historia", 24, 12));
        listaAlumnos.add(new Alumno(3, "1234643", "Néstor", "ccp3", "informatica", 23, 13));
        listaAlumnos.add(new Alumno(4, "1234644", "Filomena", "ccp4", "guarani", 22, 14));
        listaAlumnos.add(new Alumno(5, "1234645", "Paulina", "ccp5", "kurepi", 21, 15));
        listaAlumnos.add(new Alumno(6, "1234646", "Agustín", "ccp6", "rapai", 20, 16));
        listaAlumnos.add(new Alumno(7, "1234647", "Fermín", "ccp7", "boli", 19, 17));
        listaAlumnos.add(new Alumno(8, "1234648", "Octavio", "ccp8", "geografia", 18, 18));
        listaAlumnos.add(new Alumno(9, "1234649", "Gabriela", "ccp9", "chaco", 17, 19));
        listaAlumnos.add(new Alumno(10, "12346410", "Hugo", "ccp10", "asuncion", 16, 20));
        listaAlumnos.add(new Alumno(11, "12346411", "Rolandopluricardo", "ccp11", "eeuu", 15, 21));
        listaAlumnos.add(new Alumno(12, "12346412", "Laura", "ccp12", "rusia", 14, 22));
        listaAlumnos.add(new Alumno(13, "12346413", "Gaudenciotortolo", "ccp13", "china", 13, 23));
        listaAlumnos.add(new Alumno(14, "12346414", "Gerardo", "ccp14", "compact", 12, 24));
        listaAlumnos.add(new Alumno(15, "12346415", "Lourdes", "ccp15", "javascript", 11, 25));
        listaAlumnos.add(new Alumno(16, "12346416", "Lucrecia", "ccp16", "ticket", 10, 26));
        
        System.out.println("Listar todos los alumnos");
        System.out.println("********************************************************");
        listaAlumnos.stream().forEach(a -> a.imprimirDatos());
        
        System.out.println("\nObtener a los alumnos cuyos nombre empieza con L u G");
        System.out.println("********************************************************");
        listaAlumnos.stream()
                .filter(c -> c.getNombres().charAt(0) == 'L' || c.getNombres().charAt(0) == 'G')
                .forEach(c -> c.imprimirDatos());
        
        System.out.println("\nImprimir el numero de alumnos");
        System.out.println("********************************************************");
        System.out.println("El numero de alumnos es: " + listaAlumnos.stream().count());
        
        System.out.println("\nImprimir el alumno con menor edad");
        System.out.println("********************************************************");        
        System.out.println(listaAlumnos.stream().min((a1, a2) -> a1.getEdad() - a2.getEdad()));        
        
        System.out.println("\nImprimir el alumno con mayor edad");
        System.out.println("********************************************************");        
        System.out.println(listaAlumnos.stream().max((a1, a2) -> a1.getEdad() - a2.getEdad()));        
        
        System.out.println("\nEncontrar el primer Alumno y ultimo");
        System.out.println("********************************************************");
        System.out.println(listaAlumnos.stream().findFirst());
        
        System.out.println("\nlos alumnos en los que los nombres de los cursos (lenguajes) que terminan en t");
        System.out.println("********************************************************");
        listaAlumnos.stream()
                .filter(a -> a.getnombreCurso().endsWith("t"))
                .forEach(Alumno::imprimirDatos);
        
        System.out.println("\nlistar los alumnos que tienen un curso en el que el nombre continen la A");
        System.out.println("********************************************************");
        listaAlumnos.stream()
                .filter(a -> a.getnombreCurso().contains("a"))
                .forEach(Alumno::imprimirDatos);
        
        System.out.println("\nlistar a los alumnos que le tamaño de su nombre en mayor a 10 caracteres");
        System.out.println("********************************************************");
        listaAlumnos.stream().filter(a -> a.getNombres().length() > 10).forEach(System.out::println);
    }
 }
