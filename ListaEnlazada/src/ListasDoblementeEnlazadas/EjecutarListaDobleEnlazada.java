package ListasDoblementeEnlazadas;

import java.io.IOException;
import javax.swing.JOptionPane;

public class EjecutarListaDobleEnlazada {

    public static void main(String[] args) {
        ListaDoble listaDoble = new ListaDoble();
        int opcion = 0;
        int elemento;
        
        
        
        do {
            try {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(null,
                    "1. Agregar un nodo al inicio\n"
                    + "2. Agregar un nodo al final\n"
                    + "3. Mostrar Lista de inicio a fin\n"
                    + "4. Mostrar Lista de fin a inicio\n"
                    + "5. Eliminar el inicio de la lista\n"
                    + "6. Eliminar el final de la lista\n"
                    + "7. Eliminar un elemento a eleccion\n"
                    + "8. Salir\n"
                    + "Elige una Opcion del menu: \n", "Menu de Opciones..", JOptionPane.INFORMATION_MESSAGE));
            switch (opcion) {
                case 1:
                    elemento = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese un elemento",
                            "OPCION 1", JOptionPane.INFORMATION_MESSAGE));
                    listaDoble.agregrarAlInicio(elemento);
                    break;

                case 2:
                    elemento = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese un elemento",
                            "OPCION 2", JOptionPane.INFORMATION_MESSAGE));
                    listaDoble.agregarAlFinal(elemento);
                    break;

                case 3:
                    if (!listaDoble.estaVacia()) {
                        listaDoble.mostrarListaInicioFin();
                    } else {
                        JOptionPane.showMessageDialog(null, "La lista esta vacia",
                                "Lista Vacia", JOptionPane.INFORMATION_MESSAGE);
                    }

                    break;

                case 4:
                    if (!listaDoble.estaVacia()) {
                        listaDoble.mostrarListaFinInicio();
                    } else {
                        JOptionPane.showMessageDialog(null, "La lista esta vacia",
                                "Lista Vacia", JOptionPane.INFORMATION_MESSAGE);
                    }

                    break;

                case 5:
                    if (!listaDoble.estaVacia()) {

                        listaDoble.eliminarDelInicio();

                    } else {
                        JOptionPane.showMessageDialog(null, "La lista esta vacia",
                                "Lista Vacia", JOptionPane.INFORMATION_MESSAGE);
                    }

                    break;
                case 6:
                    if (!listaDoble.estaVacia()) {

                        listaDoble.eliminarDelFiaL();

                    } else {
                        JOptionPane.showMessageDialog(null, "La lista esta vacia",
                                "Lista Vacia", JOptionPane.INFORMATION_MESSAGE);
                    }

                    break;

                case 7:

                    if (!listaDoble.estaVacia()) {

                        elemento = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese un elemento a eliminar"));
                        listaDoble.eliminarCualquierElemento(elemento);

                    } else {
                        JOptionPane.showMessageDialog(null, "La lista esta vacia",
                                "Lista Vacia", JOptionPane.INFORMATION_MESSAGE);
                    }

                    break;

                case 8:
                    JOptionPane.showMessageDialog(null, "Fin del programa");
                    opcion = 5;
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "La opcion no existe vuelva a intentarlo",
                            "Error!!", JOptionPane.INFORMATION_MESSAGE);
                    break;
            }

            
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }

        } while (opcion != 8);
    }

}
