package almacendebebidas;

import java.util.Scanner;

public class Ejecutar {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Bebida bebida;//creamos el objeto de la clase 
        Almacen almacen = new Almacen();
        int opcion;

        do {
            System.out.println("**** OPCIONES DEL MENU ****");
            System.out.println("1. Agregar Bebida");
            System.out.println("2. Eliminar Bebidad");
            System.out.println("3. Mostrar Bebida");
            System.out.println("4. Calcular precio de la Bebida");
            System.out.println("5. Salir");
            System.out.print("Eliga una opcion: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    double porcentajeAzucar,
                     cantidadAzucar,
                     precioAzucar;
                    boolean promocionAzucar;
                    String marcaAzucar;

                    System.out.print("Digite el procentaje del azucar: ");
                    porcentajeAzucar = teclado.nextDouble();

                    System.out.print("Digite la promocion del azucar: ");
                    promocionAzucar = teclado.nextBoolean();

                    System.out.print("Digite la cantidad de azucar: ");
                    cantidadAzucar = teclado.nextDouble();

                    System.out.print("Digite el precio del azucar: ");
                    precioAzucar = teclado.nextDouble();

                    System.out.print("Digite la marca del azucar: ");
                    marcaAzucar = teclado.next();
                    bebida = new BebidaAzucarada(cantidadAzucar, precioAzucar, marcaAzucar, porcentajeAzucar, promocionAzucar);
                    almacen.agregarBebida(bebida);
                    System.out.println("");

                    String manatial,
                     marcaMineral;
                    double cantidadMineral,
                     precioMineral;

                    System.out.print("Digite la cantidad del mineral: ");
                    cantidadMineral = teclado.nextDouble();

                    System.out.print("Digite el precio del mineral: ");
                    precioMineral = teclado.nextDouble();

                    System.out.print("Digite la marca del mineral: ");
                    marcaMineral = teclado.next();

                    System.out.print("Digite el manatiald el mineral: ");
                    manatial = teclado.next();

                    bebida = new AguaMineral(cantidadAzucar, precioAzucar, marcaMineral, manatial);
                    almacen.agregarBebida(bebida);

                    break;

                case 2:
                    System.out.print("Digite el ID de la bebida a eliminar: ");
                    int ide = teclado.nextInt();
                    almacen.eliminarBebida(ide);

                    break;

                case 3:
                    almacen.mostrarBebidas();

                    break;

                case 4:
                    System.out.println("El precio total de la bebida es: " + almacen.calcularPrecioBebidas());
                    break;

                case 5:
                    System.out.println("\n****** gracias por la preferencia ******");
                    opcion = 5;
                    break;

                default:
                    System.out.println("\nOpcion no disponible, vuelva a intentarlo...");

                    break;

            }

        } while (opcion != opcion);

    }

}
