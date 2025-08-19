
package ClaseOptional;

import java.util.Optional;

public class OptionalSample {

    public static void main(String[] args) throws Exception {
    
        //Optional<String> value = Optional.of(null);//sale error NullPointerException
        //Optional<String> value = Optional.of("Hola Mundo");//forma coorecta
        //System.out.println(value.get()); 
        //value.ifPresent(System.out::println);
        
        //Optional<String> value = Optional.ofNullable(null);//lansa error java.util.NoSuchElementException con value.get()
        //value.ifPresent(System.out::println); //lansa vacio ofNullable
        //System.out.println(value.get()); 
        
        /*Optional<String> value = Optional.ofNullable(null);
        Runnable emptyAction = ()-> System.out.println("El valor es nulo");
        value.ifPresentOrElse(System.out::println, emptyAction);*/
        
        /*Optional<String> value = Optional.ofNullable("Tano");
        var name = value.orElse("Unknown");
        System.out.println("Nombre del sujeto es: " +name);*/
        
       /* Optional<String> value = Optional.ofNullable(null);
        System.out.println(value.isEmpty()? "Es null" : "Aceptamos operacion");*/
    
       // System.out.println(result("Este es el ", "Valor reserva"));
       
       // System.out.println(result(null, null));//lansa Exception
       
        //System.out.println("// " +result( "agsghgsa", "Default")+" //" );
        Integer result2 = result2(-5, 2);
        System.out.println(result2 == -1? "No se hace la operacion" 
                : "Se realiza la operacion -> " + result2);
    }
    
    
    /*public static String result(String value, String otherValue){
        return Optional.ofNullable(value)
                .orElseGet(() -> otherValue);
    }*/
    
     /*public static String result(String value, String otherValue){
        var otherVal = Optional.of(otherValue)
                .get();
        var concatOpt = Optional.of(value)
                .get()
                .concat(otherValue);
        return Optional.of(concatOpt)
                .get();
    }*/
    
    /* public static String result(String value, String otherValue) throws Exception{
         var otherValueOrElseThrow = Optional.ofNullable(otherValue)
                 .orElseThrow(Exception::new);
         
         return Optional.ofNullable(value)
                 .orElse(otherValueOrElseThrow);
     }*/

    public static String result(String value, String otherValue) {
        return Optional.ofNullable(value)
                .filter(String::isBlank)
                .orElse(otherValue);
    }

    public static Integer result2(Integer value, Integer otherValue){
        return Optional.of(Integer.sum(value, otherValue))
                .filter(sum-> sum>0)
                .orElse(-1);
    }


















}
