package BuscarElementoArray;

public class EjecutarArray {

    public static void main(String[] args) {
        BuscarElementos buscar = new BuscarElementos();

        int[] array = {1, 2, 3, 4, 5};

        int elementoNuscar = 6;
        buscar.mostrarArrayRecursivos(array, 0);

        System.out.println("");
        int posicionElementoEncontrado = buscar.posicionElementoRecursivo(array, elementoNuscar, 0);

        if (posicionElementoEncontrado == -1) {
            System.out.println("El elemento no se encuentra en el array");
        } else {
            System.out.println("El elemento se encuentra en la posicion es: " + posicionElementoEncontrado);
        }

    }

}
