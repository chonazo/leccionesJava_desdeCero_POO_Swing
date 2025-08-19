package IngresarNumerosListaPila;

import ListaTipoPila.*;
import javax.swing.JOptionPane;

public class ClasePrincipal {

    public static void main(String[] args) {

        int opcion = 0;
        int nodo = 0;
        Pila pila = new Pila();

        do {
            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog(null,
                        "Menu de Opciones\n\n"
                        + "1. Insertar un nodo\n"
                        + "2. Eliminar un nodo\n"
                        + "3. Comprovar si la pila esta vacia\n"
                        + "4. Ver el ultimo valor ingresado\n"
                        + "5. Ver cuantos nodos tiene la pila\n"
                        + "6. Vaciar pila\n"
                        + "7. Mostrar contenido de la pila\n"
                        + "8. Salir.\n\n"));
                switch (opcion) {

                    case 1:
                        /*JOptionPane.showInputDialog es de tipo String y nuestra variable nodo es de tipo int por lo
                        tanto debemos parsearlo para que sea de tipo Integer para eso usamos Integer.parseInt*/
                        nodo = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingresa el valor a guardar en el nodo"));
                        pila.insertarNodo(nodo);
                        break;

                    case 2://eliminar nodo seleccionado
                        if (!pila.PilaVacia()) {
                            JOptionPane.showMessageDialog(null, "Se ha eliminado correctamente!!" + pila.eliminarNodo());
                        } else {
                            JOptionPane.showMessageDialog(null, "La Lista esta vacia");
                        }

                        break;

                    case 3://ver si la pila esta vacia 

                        if (pila.PilaVacia()) {
                            JOptionPane.showMessageDialog(null, "La pila esta vacia");
                        } else {
                            JOptionPane.showMessageDialog(null, "La pila NO esta vacia");
                        }
                        break;

                    case 4: //ver ultimo valor ingresado
                        if (!pila.PilaVacia()) {
                            JOptionPane.showMessageDialog(null, "El ultimo valor ingresado es: " + pila.mostrarUltimoValorIngresado());
                        } else {
                            JOptionPane.showMessageDialog(null, "La pila esta vacia!!");
                        }
                        break;

                    case 5://ver cantidad de nodo 
                        JOptionPane.showMessageDialog(null, "La pila contiene: " + pila.tamañoPila() + " nodos");
                        break;

                    case 6: //vaciar contenido de la pila
                        if (!pila.PilaVacia()) {
                            pila.vaciarPila();
                            JOptionPane.showMessageDialog(null, "La pila se ha vaciado correctamente!!");
                        } else {
                            JOptionPane.showMessageDialog(null, "La pila ya esta vacia!!");
                        }
                        break;

                    case 7: //listar valores

                        pila.mostrarValores();

                        break;

                    case 8:

                        JOptionPane.showMessageDialog(null, "Gracias por participar");
                        opcion = 8;

                        break;

                    default:
                        JOptionPane.showMessageDialog(null, "La opcion no existe vuelva a intentar lo nuevamente");
                        break;

                }

            } catch (NumberFormatException e) {

            }

        } while (opcion != 8);
    }

}
