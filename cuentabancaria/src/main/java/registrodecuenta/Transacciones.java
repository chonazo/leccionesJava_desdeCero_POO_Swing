package registrodecuenta;

import java.util.Scanner;

public class Transacciones {

    public static int buscarNumeroDeCuenta(Cuenta cuentas[], int numeroDeCuentaAbuscar) {
        int indice = 0, iterador = 0;
        boolean numeroDeCuentaEncontrada = false;
        //mientras el iterador sea menor al arreglo cuentas y no se encuetra el numero decuenta va recorrer el arreglo
        //iterador es el buscador
        while ((iterador < cuentas.length) && (numeroDeCuentaEncontrada == false)) {
            //en el metodo getNumeroCuenta() en la posicion en que este se encuentra el numero de cuenta retorna un true
            if (cuentas[iterador].getNumeroCuenta() == numeroDeCuentaAbuscar) {
                numeroDeCuentaEncontrada = true;
                indice = iterador;
            }
            // caso contrario sigue buscando
            iterador++;
        }
        if (numeroDeCuentaEncontrada == false) {
            indice = -1;
        }
        return indice;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String nombre, apellido, dni;
        Cuenta cuentas[];
        int numeroCenta, cantidadCuentas, opcion, indiceNumeroCuenta;
        double saldo;
        //pedimos los datos del cliente
        System.out.print("Digite su nombre: ");
        nombre = teclado.next();

        System.out.print("Digite su apellido: ");
        apellido = teclado.next();

        System.out.print("Digite su DNI: ");
        dni = teclado.next();

        System.out.print("Digite la cantidad de cuentas del cliente: ");
        cantidadCuentas = teclado.nextInt();
        //aqui establecemos que en el arreglo cuentas su tamaño lo vamnos establecer en cantidadCuentas
        cuentas = new Cuenta[cantidadCuentas];

        //rellenamos las cuentas
        for (int i = 0; i < cuentas.length; i++) {
            System.out.println("Digite la " + (i + 1) + " º cuenta: ");
            System.out.print("Digite el numero de la cuenta: ");
            numeroCenta = teclado.nextInt();

            System.out.print("Digite el saldo de la cuenta: ");
            saldo = teclado.nextDouble();
            System.out.println("");
            cuentas[i] = new Cuenta(numeroCenta, saldo);
        }

        Cliente cliente = new Cliente(nombre, apellido, dni, cuentas);

        do {
            System.out.println("*********** MENU ************");
            System.out.println(" 1 . Depositar Dinero");
            System.out.println(" 2 . Retirar Dinero ");
            System.out.println(" 3 . Consultar saldo");
            System.out.println(" 4 . Salir");
            System.out.print("Elija una opcion: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Digite el numero de cuenta: ");
                    numeroCenta = teclado.nextInt();

                    indiceNumeroCuenta = buscarNumeroDeCuenta(cuentas, numeroCenta);

                    if (indiceNumeroCuenta == -1) {
                        System.out.println("Numero de cuenta no encontrada... por favor compruebelo...");
                        System.out.println("");
                    } else {
                        System.out.print("Digite la cantidad a depositar: ");
                        double cantidadDinero = teclado.nextDouble();
                        cliente.depositarDinero(indiceNumeroCuenta, cantidadDinero);
                        System.out.println("Deposito realizado con exito....");
                        System.out.println("El saldo disponible es:  " + cliente.consultarSaldo(indiceNumeroCuenta));
                    }
                    break;

                case 2:
                    System.out.print("Digite el numero de cuenta: ");
                    numeroCenta = teclado.nextInt();
                    indiceNumeroCuenta = buscarNumeroDeCuenta(cuentas, numeroCenta);

                    if (indiceNumeroCuenta == -1) {
                        System.out.println("Numero de cuenta no encontrada... por favor compruebelo...");
                        System.out.println("");
                    } else {
                        System.out.print("Digite la cantidad a retirar: ");
                        double cantidadDinero = teclado.nextDouble();
                        cliente.retirarDinero(indiceNumeroCuenta, cantidadDinero);
                        System.out.println("Retiro realizado con exito....");
                        System.out.println("El saldo disponible es:  " + cliente.consultarSaldo(indiceNumeroCuenta));
                    }

                    break;

                case 3:

                    System.out.print("Digite el numero de cuenta: ");
                    numeroCenta = teclado.nextInt();
                    indiceNumeroCuenta = buscarNumeroDeCuenta(cuentas, numeroCenta);
                    if (indiceNumeroCuenta == -1) {
                        System.out.println("Numero de cuenta no encontrada... por favor compruebelo...");
                        System.out.println("");

                    } else {

                        System.out.println("El saldo disponible es:  " + cliente.consultarSaldo(indiceNumeroCuenta));
                    }
                    break;

                case 4:
                    System.out.println("");
                    opcion = 4;
                    System.out.println("***Gracias por participar****");

                    break;

                default:
                    System.out.println("Opcion incorrecta vuelva a digitar...");
                    break;

            }

        } while (opcion != 4);
    }

}
