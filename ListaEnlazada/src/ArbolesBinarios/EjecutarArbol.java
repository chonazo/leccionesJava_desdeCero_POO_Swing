package ArbolesBinarios;

import javax.swing.JOptionPane;

public class EjecutarArbol {

    public static void main(String[] args) {
        int opcion = 0;
        int elemento;
        String nombre;
        ArbolBinario arbolito = new ArbolBinario();
        do {
            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog(null, "Elige una opcion: \n"
                        + "1. Agregar un Nodo\n"
                        + "2. Recorrer arbol inOrden\n"
                        + "3. Recorrer arbol preOrden\n"
                        + "4. Recorrer arbol postOrden\n"
                        + "5. Buscar un nodo del arbol\n"
                        + "6. Eliminar un nodo del arbol\n"
                        + "7. Salir\n",
                        "MENU DE OPCIONES", JOptionPane.QUESTION_MESSAGE));

                switch (opcion) {

                    case 1:
                        elemento = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingresa el numero del nodo",
                                "Agregar elemento", JOptionPane.QUESTION_MESSAGE));

                        nombre = JOptionPane.showInputDialog(null, "Ingresa el nombre del nodo",
                                "Agregar Nombre", JOptionPane.QUESTION_MESSAGE);

                        arbolito.agregarNodo(elemento, nombre);

                        break;

                    case 2:

                        if (!arbolito.estaVacio()) {
                            arbolito.inOrden(arbolito.raiz);
                        }

                        break;

                    case 3:

                        if (!arbolito.estaVacio()) {
                            arbolito.preOrden(arbolito.raiz);
                        }

                        break;

                    case 4:

                        if (!arbolito.estaVacio()) {
                            arbolito.postOrden(arbolito.raiz);
                        }

                        break;
                    case 5:
                        if (!arbolito.estaVacio()) {

                            elemento = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingresa el numero del nodo buscado",
                                    "Buscar elemento", JOptionPane.QUESTION_MESSAGE));

                            if (arbolito.buscarNodo(elemento) == null) {
                                JOptionPane.showMessageDialog(null, "El nodo no se encuentra en el arbol",
                                        "Nodo no encontrado...", JOptionPane.QUESTION_MESSAGE);
                            } else {
                                JOptionPane.showMessageDialog(null, "El nombre del datos es " + arbolito.buscarNodo(elemento),
                                        "NODO ENCONTRADO...", JOptionPane.QUESTION_MESSAGE);
                            }

                        } else {
                            JOptionPane.showMessageDialog(null, "El arbol esta vacio",
                                    "Arbol vacio", JOptionPane.QUESTION_MESSAGE);
                        }

                        break;

                    case 6:
                        if (!arbolito.estaVacio()) {

                            elemento = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingresa el numero del nodo que eliminar",
                                    "Eliminar elemento", JOptionPane.QUESTION_MESSAGE));

                            if (arbolito.eliminar(elemento) == false) {
                                JOptionPane.showMessageDialog(null, "El nodo no se encuentra en el arbol",
                                        "Nodo no encontrado...", JOptionPane.QUESTION_MESSAGE);
                            } else {
                                JOptionPane.showMessageDialog(null, "El nodo ha sido eliminado del arbol",
                                        "NODO ENCONTRADO...", JOptionPane.QUESTION_MESSAGE);
                            }

                        } else {
                            JOptionPane.showMessageDialog(null, "El arbol esta vacio",
                                    "Arbol vacio", JOptionPane.QUESTION_MESSAGE);
                        }

                        break;

                    case 7:
                        JOptionPane.showMessageDialog(null, "Hasta pronto...!",
                                "FIN DEL PROGRAMA", JOptionPane.QUESTION_MESSAGE);
                        opcion = 7;

                        break;

                    default:

                        JOptionPane.showMessageDialog(null, "La opcion no existe vuelva a intentarlo",
                                "ERROR DE OPCION", JOptionPane.QUESTION_MESSAGE);

                        break;

                }

            } catch (NumberFormatException ex) {
                System.out.println(ex.getMessage());
            }
        } while (opcion != 7);
    }

}
