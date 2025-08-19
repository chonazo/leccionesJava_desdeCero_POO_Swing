
package InterfazSupplier;

import java.time.LocalDate;
import java.util.Random;
import java.util.function.Supplier;

public class SupplierExample {

    public static void main(String[] args) {
        Supplier<LocalDate> date = LocalDate::now;
        var random = new Random();
        Supplier<Integer> randomInt = random::nextInt;
        usingSupplier(date);
        usingSupplier(randomInt);
    }


static <T> void usingSupplier(Supplier<T> supplier){
    System.out.println("Hacemos cierto codigo");
    System.out.println("Se objtiene: " + supplier.get());
}
    
}
