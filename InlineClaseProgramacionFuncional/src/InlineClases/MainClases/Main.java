package InlineClases.MainClases;

import SuperFuncionesClases.Clases.AlCuadrado;
import SuperFuncionesClases.Clases.AlCubo;
import SuperFuncionesClases.Clases.Aleatorio;
import SuperFuncionesClases.Clases.Impresor;
import SuperFuncionesClases.Clases.Naturales;
import SuperFuncionesClases.Clases.SoloImpares;
import SuperFuncionesClases.Clases.SoloPares;
import SuperFuncionesClases.Clases.Sumador;
import VersionImperativa.*;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Main main = new Main();
    }

    public Main() {
        //crear lista de enteros
        List<Integer> numeros = Superfunciones.proveer(10, new );
        System.out.println("Lista de numeros ");
        System.out.println(numeros);
        //lista solo pares
        // List<Integer> pares = filtrarPares(numeros);
        List<Integer> pares = Superfunciones.filtrar(numeros, new SoloPares());
        System.out.println("Superfunciones Par e Impar");
        System.out.println(pares);
        List<Integer> Impares = Superfunciones.filtrar(numeros, new SoloImpares());
        System.out.println(Impares);
        //pasar al cuadrado
        List<Integer> cuadrados = Superfunciones.transformar(pares, new AlCuadrado());
        System.out.println("Cuadrados de numeros pares");
        System.out.println(cuadrados);
        //pasar al cubo
        List<Integer> cubo = Superfunciones.transformar(Impares, new AlCubo());
        System.out.println("Cubos de los numeros impares");
        System.out.println(cubo);
        //mostrar lista de cuadrados en pantalla con retorno
        System.out.println("Impresion en pantalla de los cuadrados con retornos");
        List<Integer> mostrados = Superfunciones.actuar(cuadrados, new Impresor());
        //mostrar lista de cuadrados en pantalla sin retorno
        System.out.println("Impresion en pantalla de los cubo sin retornos solo void");
        Superfunciones.consumir(cubo, new Impresor());

        //sumar los cuadrados
        int sumar = Superfunciones.reducir(cuadrados, 0, new Sumador());
        System.out.println("Suma de los cuandrados obtenidos");
        System.out.println(sumar);
    }

}
