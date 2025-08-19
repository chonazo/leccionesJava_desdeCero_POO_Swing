package ContarLetras;

public class Cadena {

    public int cuentaCaracteres(String cadena, int indice) {
        try {
            cadena.charAt(indice);
            return 1 + cuentaCaracteres(cadena, indice + 1);
        } catch (IndexOutOfBoundsException ex) {
            return 0;
        }
    }

    public void mostrarCadena(String cadena, int indice) {
        try {
            char c;

            c = cadena.charAt(indice);
            System.out.print(c);

            mostrarCadena(cadena, indice + 1);

        } catch (IndexOutOfBoundsException ex) {

        }
    }

}
