
package ContarNumeros;

public class Numeros {
    public int contarDigitos(int x){
        int respuesta;
        if(x < 10){
            
            respuesta = 1;
        }else{
            x = x / 10;
            respuesta = 1 + contarDigitos(x);
        }
        return respuesta;
    } 
}
