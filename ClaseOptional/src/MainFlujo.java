
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Random;

public class MainFlujo {

    public static void main(String[] args) {
        MainFlujo main = new MainFlujo();
    }
    Random Random = new Random();

    private int randomInt() {
        return Random.nextInt(10);
    }

    public MainFlujo() {

        Flujo.proveer(10, this::randomInt)
                //.filtrar(NumberUtil::esPrimo)
                .filtrar(valor -> valor >= 10)
                .ordenar(Integer::compareTo)
                .transformar(NumberUtil::elevarAlCuadrado)
                .transformar(Descripcion::new)
                .actuar(System.out::println)
                .transformar(Descripcion::getValue)
                .max(Comparator.naturalOrder())
                .ifPresentOrElse(
                        valor -> System.out.println("Maximo: " + valor.doubleValue()),
                        ()-> System.out.println("No hay maximo porque el flujo esta vacio")
                );
    }

}
