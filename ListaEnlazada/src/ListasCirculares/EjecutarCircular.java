package ListasCirculares;

import ListasDoblementeEnlazadas.ListaDoble;
import javax.swing.JOptionPane;

public class EjecutarCircular {

    public static void main(String[] args) {

        ListaLC listaLC = new ListaLC();

        int opcion = 0;
        int elemento;

        do {
            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog(null,
                        "1. Agregar un nodo a la lista\n"
                        + "2. Listar lista\n"
                        + "3. Eliminar un elemento\n"
                        + "4. Salir\n"
                        + "Elige una Opcion del menu: \n", "Menu de Opciones..", JOptionPane.INFORMATION_MESSAGE));
                switch (opcion) {
                    case 1:
                        elemento = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese un elemento",
                                "OPCION 1", JOptionPane.INFORMATION_MESSAGE));
                        listaLC.insertar(elemento);
                        break;

                    case 2:
                        if (!listaLC.estaVacia()) {
                            listaLC.mnostrarLista();
                        } else {
                            JOptionPane.showMessageDialog(null, "La lista esta vacia",
                                    "Lista Vacia", JOptionPane.INFORMATION_MESSAGE);
                        }

                        break;

                    case 3:

                        elemento = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese un elemento a eliminar",
                                "OPCION 1", JOptionPane.INFORMATION_MESSAGE));

                        if (!listaLC.estaVacia()) {
                            listaLC.eliminar(elemento);
                        } else {
                            JOptionPane.showMessageDialog(null, "La lista esta vacia",
                                    "Eliminar Elemento", JOptionPane.INFORMATION_MESSAGE);
                        }
                        break;

                    case 4:
                        JOptionPane.showMessageDialog(null, "Fin del programa");
                        opcion = 4;
                        break;

                    default:
                        JOptionPane.showMessageDialog(null, "La opcion no existe vuelva a intentarlo",
                                "Error!!", JOptionPane.INFORMATION_MESSAGE);
                        break;
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }

        } while (opcion != 4);
    }

}
