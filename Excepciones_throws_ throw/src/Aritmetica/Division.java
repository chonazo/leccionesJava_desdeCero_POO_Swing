
package Aritmetica;

import excepciones.OperacionAritmetica;
import javax.management.openmbean.OpenDataException;

public class Division {
   public static int dividir(int numerador, int denominador) throws OperacionAritmetica{//thronws indica que una clase va tener una excepcion
   if(denominador == 0){
  //throw new ArithmeticException("Excepcion de tipo Aritmetica");
  throw new OperacionAritmetica("Error al dividir entre cero");//throw lanza el error indicado
   }
   return numerador/denominador;
   }

}
