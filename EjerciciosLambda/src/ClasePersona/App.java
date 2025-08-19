
package ClasePersona;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

public class App {
    
    public static int getAge(LocalDate birthDate){
        //recive una variable de tipo LocalDate y devuelve la edad segun la fecha del sistema en un entero 
        return Period.between(birthDate, LocalDate.now()).getYears();
    }
    
    public static void printList(List<?> list){
     list.forEach(System.out::println);
    }
}
