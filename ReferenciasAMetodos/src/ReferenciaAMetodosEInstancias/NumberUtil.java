package ReferenciaAMetodosEInstancias;


public class NumberUtil {
//se define privado el constructor para no instanciar la clase
    private NumberUtil() {
    }
    
    public static boolean esPrimo(int valor) {
        for (int i = 2; i < valor; i++) {
            if (valor % i == 0) {
                return false;
            }
        }
        return true;
    }
    
    public static int elevarAlCuadrado(int valor){
        return valor * valor;
    }
}
