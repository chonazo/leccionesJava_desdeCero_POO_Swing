package tablero;

import java.util.Scanner;

public class Movimiento {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        //variables para movimiento
        int x, y;
        //variable para los comando switch case:
        int opcion;
        //variable para elegir movimineto 
        int mover = 0;

        System.out.print("Digite la posicion inicial de (X) : ");
        x = teclado.nextInt();

        System.out.print("Digite la posicion inicial de (Y) : ");
        y = teclado.nextInt();

        //establecemos nuestro objeto tablero
        Tablero tablero = new Tablero(x, y);

        do {
            tablero.Menu();
            opcion = teclado.nextInt();
            if (opcion != 5) {
                System.out.print("Digite cuantas posiciones quiere moverse: ");
                mover = teclado.nextInt();

            }
            switch (opcion) {
                case 1:
                    tablero.moverArriba(mover);
                    break;
                case 2:
                    tablero.moverDerecha(mover);
                    break;
                case 3:
                    tablero.moverAbajo(mover);
                    break;
                case 4:
                    tablero.moverIzquierda(mover);
                    break;
                case 5:
                    opcion = 5;
                    System.out.println("****Gracias por participar*****");
                    System.out.print("usted se encuentra en la posicion (X) " + tablero.getX() + " (Y) " + tablero.getY());
                    System.out.println("");
                    break;
                default:
                    System.out.println("la opcion no es valido, vuelva a digitar");
                    break;

            }
            System.out.println(" su posicion actual es: (X) " + tablero.getX() + " (Y) " + tablero.getY());
        } while (opcion != 5);

    }

}
