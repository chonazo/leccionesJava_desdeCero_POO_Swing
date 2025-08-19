package cajeroautomatico;

import javax.swing.JOptionPane;
import javax.swing.JRootPane;

public class Cajero {
//cramos los atributos de la calse

    public int saldo = 900000;
    public String contraseña = "holamundo";

    public void mostrarMenu() {

        int opcion = 0;

        do {
            //imprimimos menu
            String cadena = JOptionPane.showInputDialog(null, ""
                    + "1. Consutar Saldo\n"
                    + "2. Depositar Dinero\n"
                    + "3. Retirar Dinero\n"
                    + "4. Cambiar Clave\n"
                    + "5. Salir");
            //si cadena no esta vacio, y se puede convertir en entero 
            if (cadena != null && ValidacionNumero.isNum(cadena)) {
                opcion = Integer.parseInt(cadena);
                switch (opcion) {
                    case 1:
                        consultarSaldo();
                        break;

                    case 2:
                        depositar();
                        break;

                    case 3:
                        retirar();

                        break;

                    case 4:
                        cambiarcalve();
                        break;

                    case 5:
                        opcion = 5;
                        JOptionPane.showMessageDialog(null, "Gracias!!! nos vemos pronto...");
                        break;

                    default:
                        JOptionPane.showMessageDialog(null, "Error, opcion no disponible, vuelva a intentarlo");
                        break;

                }
            }
        } while (opcion != 5);

    }

    public void depositar() {
        String cadena;
        int deposito = 0;

        cadena = JOptionPane.showInputDialog(null, "Digite la cantidad a depositar: ");
        if (cadena != null && !cadena.equals("") && ValidacionNumero.isNum(cadena)) {
            deposito = Integer.parseInt(cadena);

            if (deposito > 0) {
                saldo += deposito;
                JOptionPane.showMessageDialog(null, "El saldo actual es de: " + saldo);

            } else {
                JOptionPane.showMessageDialog(null, "El monto a depositar debe ser superior a cero...");

            }

        }

    }

    public void retirar() {
        String cadena;
        cadena = JOptionPane.showInputDialog(null, "Digite su clave por favor : ");
        if (cadena == null) {

        } else {
            if (!cadena.equals("") && cadena.equals(contraseña)) {
                cadena = JOptionPane.showInputDialog(null, ""
                        + "a) 5000\n"
                        + "b) 10000\n"
                        + "c) 20000\n"
                        + "d) 50000\n"
                        + "e) 100000\n"
                        + "f) Otra cantidad");

                if (cadena != null && !cadena.equals("")) {
                    switch (cadena) {
                        case "a":
                            if ((saldo - 5000) >= 10000) {
                                saldo -= 5000;
                                JOptionPane.showMessageDialog(null, "El saldo actual es de: " + saldo);
                            }

                            break;

                        case "b":
                            if ((saldo - 10000) >= 10000) {
                                saldo -= 10000;
                                JOptionPane.showMessageDialog(null, "El saldo actual es de: " + saldo);
                            }

                            break;

                        case "c":
                            if ((saldo - 20000) >= 10000) {
                                saldo -= 20000;
                                JOptionPane.showMessageDialog(null, "El saldo actual es de: " + saldo);
                            }

                            break;

                        case "d":
                            if ((saldo - 50000) >= 10000) {
                                saldo -= 50000;
                                JOptionPane.showMessageDialog(null, "El saldo actual es de: " + saldo);
                            }

                            break;

                        case "e":
                            if ((saldo - 100000) >= 10000) {
                                saldo -= 100000;
                                JOptionPane.showMessageDialog(null, "El saldo actual es de: " + saldo);
                            }

                            break;

                        case "f":
                            cadena = JOptionPane.showInputDialog(null, "Digite la cantidad a retirar: ");
                            if (cadena != null && !cadena.equals("") && ValidacionNumero.isNum(cadena) && (saldo - Integer.parseInt(cadena) >= 10000) && (Integer.parseInt(cadena) > 0)) {
                                saldo -= Integer.parseInt(cadena);
                                 JOptionPane.showMessageDialog(null, "Su saldo actual es de: " + saldo);
                            }
                           
                            break;
                        default:
                            JOptionPane.showMessageDialog(null, "La opcion es incorrecta, vuelva a digitar...");
                            break;

                    }

                }

            } else {
                JOptionPane.showMessageDialog(null, "La contraseña es incorrecta, digite de nuevo: ");
            }
        }

    }

    public void cambiarcalve() {
        String auxiliar;
        String contraseñaNueva;

        auxiliar = JOptionPane.showInputDialog(null, "Digite su contraseña actual: ");
        if (auxiliar != null && !auxiliar.equals("") && auxiliar.equals(contraseña)) {
            contraseñaNueva = JOptionPane.showInputDialog("Digite su contraseña nueva: ");

            if (contraseñaNueva != null && !contraseñaNueva.equals("") && contraseñaNueva.length() > 3) {
                auxiliar = null; //dejamo vacio nuestro auxiliar
                //validamos que el auxiliar es igual que nuestro atributo contraseña
                auxiliar = contraseña; //auxiliar que es igual a nuestra contraseña esta vacia
                JOptionPane.showMessageDialog(null, "Su clave anterior es: " + auxiliar);
                JOptionPane.showMessageDialog(null, "Su nueva clave es: " + contraseñaNueva);
                //ahora aqui establecemos que contraseña (que estaba vacia) es igual a la contraseñaNueva 
                //que digito el usuario, por lo tanto ahora contraseña ya tiene nuevo valor (se cambio la contraseña)
                contraseña = contraseñaNueva; 
            } else {
                JOptionPane.showMessageDialog(null, "Digite una clave nueva que tenga mas de 3 caracteres...");
            }

        } else {

            JOptionPane.showMessageDialog(null, "Su clave es incorrecta, vuelva a digitar: ");

        }

    }

    public void consultarSaldo() {
        JOptionPane.showMessageDialog(null, "Su saldo actual es de: " + saldo);

    }
}
