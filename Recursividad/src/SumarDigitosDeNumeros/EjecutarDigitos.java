
package SumarDigitosDeNumeros;

public class EjecutarDigitos {

    public static void main(String[] args) {
       
        Numeros numeros = new Numeros();
        
        int resultado = numeros.sumarDigitos(258);
        
        System.out.println("La suma de los digitos ingresados es: "+resultado);
    }
    
}
