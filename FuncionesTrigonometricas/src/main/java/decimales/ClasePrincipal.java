package decimales;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;

public class ClasePrincipal {

    public static void main(String[] args) {
        double numero = 2;
        double raiz = Math.sqrt(numero);
        System.out.println("La raiz cuadrada de " + numero + " es: " + raiz);

        //Utilizando la clase DecimalFormat
        DecimalFormat df = new DecimalFormat("#.0000");
        System.out.println("La raiz cuadrada de " + numero + " es: " + df.format(raiz));

        //Utilizando String format
        System.out.println("La raiz cuadrada de " + numero + " es: " + String.format("%.3f", raiz));
        
        //Utilizando String Math.round
        System.out.println("La raiz cuadrada de " + numero + " es: " + (double)Math.round(raiz*100d)/100);
        
        //Utilizando la clase BigDecimal
        BigDecimal bd = new BigDecimal(raiz);
        bd = bd.setScale(1, RoundingMode.HALF_UP);
        System.out.println("La raiz cuadrada de " + numero + " es: " + bd.doubleValue());
    }

}
