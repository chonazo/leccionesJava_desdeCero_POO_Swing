
package UnaryOperatorBinaryOperator;

import java.util.List;
import java.util.function.BinaryOperator;

public class BiUnaryOperatorClase {

    public static void main(String[] args) {
         
         BinaryOperator<String> biOp=(text,word)-> text.replace(word, "");
         var text = "tres tristes tigres comian trigo en un trigal";
         var word ="tr";
         System.out.println(biOp.apply(text, word));
         
         BinaryOperator<Integer> biOp2 = BinaryOperator.maxBy(Integer::compareTo);
         BinaryOperator<Integer> biOp3 = BinaryOperator.minBy(Integer::compareTo);
         System.out.println(biOp2.apply(1000, 300));
         System.out.println(biOp3.apply(1000, 300));
    }
    
}
