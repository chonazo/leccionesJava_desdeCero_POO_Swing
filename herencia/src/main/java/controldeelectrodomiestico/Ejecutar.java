package controldeelectrodomiestico;

import java.util.Scanner;

public class Ejecutar {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Electrodomestico[] listaElectrodomesticos = new Electrodomestico[3];
        int opcion;

        //Registramos nuestros electrodomesticos
        for (int i = 0; i < listaElectrodomesticos.length;) {

            System.out.println("\nDigite una opcion : ");
            System.out.println("1 . Agregar electrodoméstico  ");
            System.out.println("2 . Agregar lavadora ");
            System.out.println("3 . Agregar televisión");
            System.out.print("Digite una opcion : ");
            opcion = teclado.nextInt();

            if (opcion == 1 || opcion == 2 || opcion == 3) {
                switch (opcion) {
                    case 1:
                        String colorElectrodomestico;
                        char consumoEnergeticoElectrodomestico;
                        double precioBaseElectrodomestico,
                         pesoElectrodomestico;

                        System.out.print("Digite un color: ");
                        colorElectrodomestico = teclado.next();

                        System.out.print("Digite el consumo energetico: ");
                        consumoEnergeticoElectrodomestico = teclado.next().charAt(0);

                        System.out.print("Digite el precio base: ");
                        precioBaseElectrodomestico = teclado.nextDouble();

                        System.out.print("Digite el peso: ");
                        pesoElectrodomestico = teclado.nextDouble();

                        listaElectrodomesticos[i] = new Electrodomestico(colorElectrodomestico, consumoEnergeticoElectrodomestico, precioBaseElectrodomestico, pesoElectrodomestico);
                        System.out.println("Electrodomestico agregado");
                        i++;
                        break;

                    case 2:
                        String colorLavadora;
                        char consumoEnergeticoLavadora;
                        double precioBaseLavadora,
                         pesoLavadora;
                        int cargarLavadora;

                        System.out.print("Digite un color: ");
                        colorLavadora = teclado.next();

                        System.out.print("Digite el consumo energetico: ");
                        consumoEnergeticoLavadora = teclado.next().charAt(0);

                        System.out.print("Digite el precio base: ");
                        precioBaseLavadora = teclado.nextDouble();

                        System.out.print("Digite el peso: ");
                        pesoLavadora = teclado.nextDouble();

                        System.out.print("Digite la carga: ");
                        cargarLavadora = teclado.nextInt();

                        listaElectrodomesticos[i] = new Lavadora(colorLavadora, consumoEnergeticoLavadora, precioBaseLavadora, pesoLavadora, cargarLavadora);
                        System.out.println("Lavadora agregado");
                        i++;
                        break;

                    case 3:
                        String colorTelevisor;
                        char consumoEnergeticoTelevisor;
                        double precioBaseTelevisor,
                         pesoTelevisor;
                        int resolucion;
                        boolean sincronicadorTDT;

                        System.out.print("Digite un color: ");
                        colorTelevisor = teclado.next();

                        System.out.print("Digite el consumo energetico: ");
                        consumoEnergeticoTelevisor = teclado.next().charAt(0);

                        System.out.print("Digite el precio base: ");
                        precioBaseTelevisor = teclado.nextDouble();

                        System.out.print("Digite el peso: ");
                        pesoTelevisor = teclado.nextDouble();

                        System.out.print("Digite la resolucion: ");
                        resolucion = teclado.nextInt();

                        System.out.print("Digite el sincronicadorTDT: ");
                        sincronicadorTDT = teclado.nextBoolean();

                        listaElectrodomesticos[i] = new Televisor(colorTelevisor, consumoEnergeticoTelevisor, precioBaseTelevisor, pesoTelevisor, resolucion, sincronicadorTDT);
                        System.out.println("Televisor agregado");
                        i++;
                        break;

                    default:
                        System.out.println("Opcion no disponible, vuelva a intentarlo");
                        break;

                }

            }
        }
        double sumaElectrodomestico = 0;
        double sumaTelevisor = 0;
        double sumaLavarropas = 0;
        //recorremos nuestra lista de electrodomestico
        for (int i = 0; i < listaElectrodomesticos.length; i++) {
            if (listaElectrodomesticos[i] instanceof Electrodomestico) {
                sumaElectrodomestico += listaElectrodomesticos[i].obtenerPrecioFinal();
            }
            if (listaElectrodomesticos[i] instanceof Lavadora) {
                sumaLavarropas += listaElectrodomesticos[i].obtenerPrecioFinal();

            }
            if (listaElectrodomesticos[i] instanceof Televisor) {
                sumaTelevisor += listaElectrodomesticos[i].obtenerPrecioFinal();

            }
        }

        //mostramos lasuma de los eletrodomesticos
        System.out.println("La suma de los electrodomesticos es: " + sumaElectrodomestico);
        System.out.println("La suma de los Lavadora es: " + sumaLavarropas);
        System.out.println("La suma de los televisor es: " + sumaTelevisor);
    }

}
