package cajeroautomatico;

import java.util.Scanner;

public class ejecucion {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int saldoInicial = 1000;
        int deposito = 0;
        int retiro = 0;
        int cont;
        int opcion;

        Operaciones operaciones = new Operaciones(saldoInicial, retiro, deposito);
        operaciones.Contraseña();
        

        do {
            System.out.println("******** MENU ************");
            System.out.println("1. Consultar saldo.");
            System.out.println("2. Despòsitar Dinero.");
            System.out.println("3. Retirar Dinero.");
            System.out.println("4. Salir.");
            System.out.print("Digite una de estas opciones ");
            opcion = teclado.nextInt();

            switch (opcion) {

                case 1:
                    System.out.println("Su saldo actual es: " + operaciones.getSaldoInicial());
                    break;

                case 2:

                    System.out.print("ingrese un monto a depositar: ");
                    deposito = teclado.nextInt();

                    operaciones.depositarDinero(deposito);

                    System.out.println("Su saldo actual es de: " + operaciones.getSaldoInicial());

                    break;

                case 3:
                    System.out.print("ingrese un monto a retirar: ");
                    retiro = teclado.nextInt();
                    operaciones.retirarDinero(deposito);

                    System.out.println("Usted retiro: " + retiro);
                    System.out.println("su saldo acual es " + operaciones.getSaldoInicial());

                    break;

                case 4:
                    opcion = 4;

                    System.out.println("Gracias por la preferencia.");

                    break;

                default:
                    System.out.println("Opcion no disponible intente de nuevo");
                    break;
            }

        } while (opcion != 4);

    }

}
