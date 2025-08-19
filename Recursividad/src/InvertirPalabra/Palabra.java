package InvertirPalabra;

public class Palabra {

    public String invertirPalabra(String palabra, int longitud) {

        if (longitud == 0) {

            return palabra.charAt(longitud) + "";
        } else {
            return palabra.charAt(longitud) + invertirPalabra(palabra, longitud - 1);
        }
    }
    
}
