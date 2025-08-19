
package SumarDigitosDeNumeros;

public class Numeros {
    
    public int sumarDigitos(int x){
        if (x < 10) {
            
            return x;
            
        }else{
            return (x % 10) + sumarDigitos(x /10);
        }
    }
}
