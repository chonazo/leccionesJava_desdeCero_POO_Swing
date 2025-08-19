package SuperFuncionesClases;

import SuperFuncionesClases.Clases.AlCubo;
import SuperFuncionesClases.Clases.Impresor;
import SuperFuncionesClases.Clases.Naturales;
import SuperFuncionesClases.Clases.SoloPares;
import SuperFuncionesClases.Clases.Sumador;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Main main = new Main();
    }

    public Main() {
        //crear lista de enteros
        List<Integer> numeros = Superfunciones.proveer(10, new Naturales());
        System.out.println("Lista de numeros ");
        System.out.println(numeros);

        //lista solo pares
        // List<Integer> pares = filtrarPares(numeros);
        List<Integer> filtrados = Superfunciones.filtrar(numeros, new SoloPares());
        System.out.println("Superfunciones Par e Impar");
        System.out.println(filtrados);

        //cubos y cuadrados
        List<Integer> transformados = Superfunciones.transformar(filtrados, new AlCubo());
        System.out.println(transformados);

        //mostrar cada cuadro por pantalla y retornar lista
        List<Integer> actuados = Superfunciones.actuar(transformados, new Impresor());
        //mostrar cada cuadro por pantalla y no retorna nada
        Superfunciones.consumir(transformados, new Impresor());

        //obtener la sumar los cuadrados
        int total = Superfunciones.reducir(numeros, 0, new Sumador());
        System.out.println("Reduccion: " + total);
    }

}
