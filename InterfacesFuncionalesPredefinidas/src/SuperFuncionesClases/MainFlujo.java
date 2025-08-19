package SuperFuncionesClases;

import java.util.List;
import java.util.Random;

public class MainFlujo {

    public static void main(String[] args) {
        MainFlujo main = new MainFlujo();
    }

    public MainFlujo() {
        Random Random = new Random();
        Integer total = Flujo.proveer(10, () -> Random.nextInt(10))
                .filtrar(valor -> valor % 2 == 0)
                .transformar(valor -> valor * valor)
                .actuar(valor -> System.out.println(valor))
                .reducir(0, (valor1, valor2) -> valor1 + valor2);
        System.out.println("Reduccion: " + total);
    }

}
