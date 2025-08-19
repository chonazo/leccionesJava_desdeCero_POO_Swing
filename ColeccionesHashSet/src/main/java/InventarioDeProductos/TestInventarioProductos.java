package InventarioDeProductos;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.TreeMap;

public class TestInventarioProductos {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        teclado.useDelimiter("\n");

        HashMap<String, Integer> invertario = new HashMap<>();
        TreeMap<String, Integer> inventarioOrdenado;

        int opcion = 0;

        System.out.println("Inventario de Productos");
        System.out.println("---------------------------------");

        while (opcion != 8) {
            System.out.println("\nSelecciones una opcion...");
            System.out.println("1. Añadir Producto");
            System.out.println("2. Aumentar Stock de un producto");
            System.out.println("3. Eliminar Stock de un Producto");
            System.out.println("4. Listar Productos Y su Stock");
            System.out.println("5. Eliminar un Producto");
            System.out.println("6. Ordenar Productos Ascendentemente");
            System.out.println("7. Ordenar Productos Descendentemente");
            System.out.println("8. Salir de la Aplicacion");

            try {
                System.out.print("Elija una opcion: ");
                opcion = teclado.nextInt();

                String producto;
                int stock, stockActual;

                switch (opcion) {
                    case 1://agregar un producto 
                        System.out.print("\nDigite nombre del producto: ");
                        producto = teclado.next();
                        if (invertario.containsKey(producto)) {//si ya existe el producto
                            System.out.println("El producto ya existe, no se puede añadir");

                        } else {
                            invertario.put(producto, 0);
                            System.out.println("Se ha añadido el producto");
                        }

                        break;

                    case 2: //aumentar stock 
                        System.out.print("\nDigite nombre del producto: ");
                        producto = teclado.next();

                        if (invertario.containsKey(producto)) {//si ya existe el producto
                            System.out.println("\nDigite la cantidad");
                            stock = teclado.nextInt();

                            if (stock > 0) {
                                stockActual = invertario.get(producto);
                                invertario.put(producto, stockActual + stock);
                                System.out.println("Se ha añadido " + stock + " de stock al producto " + producto + ".");
                            } else {
                                System.out.println("****** Atencion ******");
                                System.out.println("no se puede añadir un stock negativo ");

                            }

                        } else {
                            System.out.println("****** Atencion ******");
                            System.out.println("El producto no existe ");
                        }

                        break;

                    case 3://Eliminar stock
                        System.out.print("\nDigite nombre del producto: ");
                        producto = teclado.next();

                        if (invertario.containsKey(producto)) {
                            System.out.print("Digite el numero de staock a eliminar: ");
                            stock = teclado.nextInt();

                            if (stock > 0) {
                                stockActual = invertario.get(producto);
                                if (stockActual > stock) {
                                    invertario.put(producto, stockActual - stock);
                                } else {
                                    System.out.println("********** Atencion ************");
                                    System.out.println("** No hay stock para eliminar **");
                                    System.out.println("--------------------------------");
                                }
                            } else {
                                System.out.println("********** Atencion **********");
                                System.out.println("No puede dar un valor negativo");
                                System.out.println("------------------------------");
                            }

                        } else {
                            System.out.println("/////////////////////");
                            System.out.println("El producto no existe");
                            System.out.println("/////////////////////");
                        }

                        break;

                    case 4://listar
                        for (String i : invertario.keySet()) {
                            stock = invertario.get(i);
                            System.out.println("***************************");
                            System.out.println("Clave: " + i);
                            System.out.println("Stock: " + stock);
                            System.out.println("***************************");
                        }

                        break;

                    case 5://Eliminar producto
                        System.out.print("\nDigite nombre del producto a eliminar: ");
                        producto = teclado.next();

                        if (invertario.containsKey(producto)) {
                            invertario.remove(producto);
                            System.out.println("**************************");
                            System.out.println("El Producto fue eliminado");
                            System.out.println("**************************");
                        } else {
                            System.out.println("/////////////////////");
                            System.out.println("No existe el producto");
                            System.out.println("/////////////////////");
                        }

                        break;

                    case 6://ordenar ascendentemente
                        inventarioOrdenado = new TreeMap<>(new OrdenacionProductosAsc());
                        inventarioOrdenado.putAll(invertario);

                        for (String i : inventarioOrdenado.keySet()) {
                            stock = inventarioOrdenado.get(i);
                            System.out.println("***********************");
                            System.out.println("Clave: " + i);
                            System.out.println("Stock: " + stock);
                            System.out.println("////////////////////////////////////////");
                        }
                        break;
                    case 7:
                        inventarioOrdenado = new TreeMap<>(new OrdenacionProductosDesc());
                        inventarioOrdenado.putAll(invertario);

                        for (String i : inventarioOrdenado.keySet()) {
                            stock = inventarioOrdenado.get(i);
                            System.out.println("***********************");
                            System.out.println("Clave: " + i);
                            System.out.println("Stock: " + stock);
                            System.out.println("////////////////////////////////////////");
                        }

                        break;

                    case 8:

                        System.out.println("");
                                
                        System.out.println("********************");
                        System.out.println("*** Hasta pronto ***");
                        System.out.println("********************");
                        break;

                    default:
                        System.out.println("-----------------------------------");
                        System.out.println("Opcion incorrecta vuelva a intentar");
                        System.out.println("-----------------------------------");
                        break;

                }

            } catch (InputMismatchException excepcion) {
                System.out.println("****** Atencion ******");
                System.out.println("Solo se permite digitar NUMEROS para las opciones!! ");
                System.out.println("Vuelva a intentarlo..");
                teclado.next();

            }
        }

    }
}
