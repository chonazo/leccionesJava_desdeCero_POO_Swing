/* Genera un numero aleatorio entre dos numeros, entre el minimo y el maximo
@param minimo
@param maximo
@return numero entre minimo y maximo
 */
package Clase_Personas;

public class MetodosSueltos {

    public static int generaNumeroAleatorio(int minimo, int maximo) {
        int num = (int) Math.floor(Math.random() * (minimo - (maximo + 1)) + (maximo + 1));
        return num;
    }
    
    public static final String[] MATERIA = {"Matematicas","Filosofia","Fisica"};

}
