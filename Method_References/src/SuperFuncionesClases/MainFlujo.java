package SuperFuncionesClases;

import static SuperFuncionesClases.NumberUtil.*;
import java.util.List;
import java.util.Random;

public class MainFlujo {

    public static void main(String[] args) {
        MainFlujo main = new MainFlujo();
    }
        Random Random = new Random();
        private int randomInt(){
            return Random.nextInt(10);
        }
        
        
    public MainFlujo() {
                      //Flujo.proveer(10, () -> randomInt())
        Integer total = Flujo.proveer(10, this::randomInt)
                //.filtrar(valor -> esPrimo(valor))
                .filtrar(NumberUtil::esPrimo) //esto es equivalente a  .filtrar(valor -> esPrimo(valor))
                //.transformar(valor -> elevarAlCuadrado(valor))
                .transformar(NumberUtil::elevarAlCuadrado)
                //.actuar(valor -> System.out.println(valor))
                .actuar(System.out::println)
                //.reducir(0, (valor1, valor2) -> Integer.sum(valor1, valor2));
                .reducir(0, Integer::sum);
        System.out.println("Reduccion: " + total);
    }

}
