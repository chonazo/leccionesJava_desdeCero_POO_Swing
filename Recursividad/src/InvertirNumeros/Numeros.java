
package InvertirNumeros;

public class Numeros {
    
    public int invertirNumero(int num, int inv){
        if(num > 0){
            
            return invertirNumero(num / 10, num % 10 + inv*10);
            
        }else{
            return inv;
        }
    }
    
}
