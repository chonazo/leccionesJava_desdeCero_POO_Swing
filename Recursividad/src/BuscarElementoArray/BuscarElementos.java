package BuscarElementoArray;

public class BuscarElementos {

    public void mostrarArrayRecursivos(int array[], int indice) {

        if (indice != array.length) {

            System.out.print("[ " + array[indice] + " ]");
            mostrarArrayRecursivos(array, indice + 1);

        }
    }

    public int posicionElementoRecursivo(int[] array, int elementoBuscar, int indice) {
        if (indice == array.length || array[indice] == elementoBuscar) {
            if (indice == array.length) {
                return -1;
            } else {
                return indice;
            }
        } else {
            return posicionElementoRecursivo(array, elementoBuscar, indice + 1);
        }
    }
}
