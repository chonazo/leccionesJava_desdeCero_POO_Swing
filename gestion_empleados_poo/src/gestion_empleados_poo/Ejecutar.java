package gestion_empleados_poo;

import java.util.Scanner;

public class Ejecutar {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Comercial comercial;
        Repartidor repartidor;
        int opcion;

        do {
            System.out.println("****** PLUS PARA EMPLEADOS ******");
            System.out.println("1. PLUS COMERCIAL");
            System.out.println("2. PLUS REPARTIDOR");
            System.out.println("3. SALIR");
            System.out.print("1. ELIGA UNA OPCON: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    String nombreComercial;
                    double salarioComercial,
                     comision;
                    int edadComercial;

                    System.out.print("Digite el nombre del empleado comercial: ");
                    nombreComercial = teclado.next();

                    System.out.print("Digite el salario del empleado comercial: ");
                    salarioComercial = teclado.nextDouble();

                    System.out.print("Digite su comision: ");
                    comision = teclado.nextDouble();

                    System.out.print("Digite su edad: ");
                    edadComercial = teclado.nextInt();

                    comercial = new Comercial(comision, nombreComercial, edadComercial, salarioComercial);
                    System.out.println(comercial.toString());
                    comercial.plus();
                    break;

                case 2:
                    String nombreRepartidor,
                     zona;
                    double salarioRepartidor;
                    int edadRepartidor;

                    System.out.print("Digite el nombre del Repartidor: ");
                    nombreRepartidor = teclado.next();

                    System.out.print("Digite el salario del repartidor: ");
                    salarioRepartidor = teclado.nextDouble();

                    System.out.print("Digite su zona de reparto: ");
                    zona = teclado.next();

                    System.out.print("Digite su edad: ");
                    edadRepartidor = teclado.nextInt();
                    
                    repartidor = new Repartidor(zona, nombreRepartidor, edadRepartidor, salarioRepartidor);
                    System.out.println(repartidor.toString());
                    repartidor.plus();
                    break;

                case 3:
                    System.out.println("GRACIAS.. HASTA PRONTO..");
                    System.out.println("***FIN DEL PROGRAMA ****");
                    System.out.println("");
                    break;
                default:
                    System.out.println("La opcion no existe, vuelva intentarlo. ");
                    System.out.println("");
                    break;

            }
        } while (opcion != 3);

    }

}
