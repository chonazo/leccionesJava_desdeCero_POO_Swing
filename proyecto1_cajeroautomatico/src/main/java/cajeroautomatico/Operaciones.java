package cajeroautomatico;

import java.util.Scanner;

public class Operaciones {

    Scanner teclado = new Scanner(System.in);
    private int saldoInicial;
    private int retiro, deposito;

    public Operaciones(int saldoInicial, int retiro, int deposito) {
        this.saldoInicial = saldoInicial;
        this.retiro = retiro;
        this.deposito = deposito;
    }

    public int getSaldoInicial() {
        return saldoInicial;
    }

    public int getRetiro() {
        return retiro;
    }

    public int getDeposito() {
        return deposito;
    }

    public void depositarDinero(int deposito) {

        if (deposito > 0) {
            saldoInicial += deposito;

        } else {
            System.out.println("Su deposito debe ser mayor a cero");
        }

    }

    public void retirarDinero(int deposito) {

        if (deposito <= 1000) {
            saldoInicial -= deposito;

        } else {
            System.out.println("Su retiro debe ser menor a su saldo");
        }

    }

    public void Contraseña() {
        String cont;
        String pass = "1234";
        int datos = 1;

        do {

            System.out.print("Digite su contraseña: ");
            cont = teclado.nextLine();

            if (cont.equals(pass)) {
                System.out.println("Contraseña correcta puede continuar...");
                datos = 2;

            } 
            
            else {
                System.out.println("Contraseña incorrecta digite de nuevo");
                datos = 1;
            }
            
        
        } while (datos != 2);

    }
}
