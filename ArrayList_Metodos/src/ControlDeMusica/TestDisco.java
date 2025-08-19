package ControlDeMusica;

import java.util.Scanner;

public class TestDisco {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Cancion cancion = new Cancion();
        Persona persona = new Persona();
        Albun albun = new Albun();

        int opcion;

        do {
            System.out.println("******************************************************");
            System.out.println("Menu de Software de Disquera");
            System.out.println("1. Agregar un Interprete y una musica del interprete ");
            System.out.println("2. Listar albun ");
            System.out.println("3. Eliminar musica");
            System.out.println("4. Salir");
            System.out.print("Escriba una opcion a elegir: ");
            opcion = teclado.nextInt();
            System.out.println("*****************************************************");
            System.out.println("");

            switch (opcion) {
                case 1:

                    int edadP = 0;
                    System.out.println("Datos del cantante");
                    System.out.print("Escriba nombre del cantante: ");
                    String nombreP = teclado.next();

                    System.out.print("Escriba la edad del cantante: ");
                    edadP = teclado.nextInt();

                    System.out.print("Escriba la edad del cantante: ");
                    edadP = teclado.nextInt();

                    System.out.print("Sexo del cantante: ");
                    char sexo = teclado.next().charAt(0);

                    persona = new Persona(nombreP, edadP, sexo);

                    System.out.println("*********************************");
                    System.out.println("Datos de la musica");

                    System.out.print("Escriba nombre de la musica: ");
                    String nombreM = teclado.next();

                    System.out.print("Escriba duracion de la musica: ");
                    int duracion = teclado.nextInt();

                    System.out.print("Es en vivo: ");
                    boolean isVivo = teclado.nextBoolean();

                    cancion = new Cancion(nombreM, duracion, isVivo, persona);

                    albun.agregarCancion(cancion);

                    break;

                case 2:
                    //listar canciones
                    System.out.println("************************************");
                    System.out.println("Interprete y canciones disponibles ");
                    albun.listarCanciones();
                    System.out.println("************************************");
                    break;

                case 3:
                    //eliminar canciones
                    System.out.print("Escriba nombre de la cancion a eliminar: ");
                    String eliminarC = teclado.next();

                    albun.eliminarCanciones(eliminarC);

                    System.out.println("la cancion ha sido eliminado correctamente......");
                    break;

                case 4:
                    System.out.println("Hasta luego");
                    opcion = 4;
                    break;
                default:
                    System.out.println("La opcion no existe vuelva a intentarlo");
                    break;
            }

        } while (opcion != 4);

        /* Persona persona1 = new Persona("Jose Guadalupe", 50, 'M');
        Persona persona2 = new Persona("Alder Alcide", 35, 'M');
        Cancion cancion1 = new Cancion("Adoro", 180, true, persona1);
        Cancion cancion2 = new Cancion("La Navidad ya va llegar", 180, false, persona2);

        Albun albun = new Albun();
        albun.agregarCancion(cancion1);
        albun.agregarCancion(cancion2);
        albun.listarCanciones();*/
    }

}
