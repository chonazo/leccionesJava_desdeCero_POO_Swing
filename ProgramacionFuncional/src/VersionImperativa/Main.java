package VersionImperativa;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Main main = new Main();
    }

    public Main() {
        //crear lista de enteros
        List<Integer> numeros = crearLista();
        System.out.println(numeros);
        //lista solo pares
        List<Integer> pares = filtrarPares(numeros);
        System.out.println(pares);
        //pasar al cuadrado
        List<Integer> cuadrados = elevarAlCuadrado(pares);
        System.out.println(cuadrados);
        //mostrar lista en pantalla
        List<Integer> mostrados = mostrarLista(cuadrados);
        //sumar los cuadrados
        int total = sumarLista(mostrados);
        System.out.println("La suma es: "+total);

    }

    private List<Integer> crearLista() {
        System.out.println("Los numeros agregados son");
        return List.of(0, 1, 2, 3, 5, 8,
                13, 21, 34, 55, 89, 144);

    }

    private List<Integer> filtrarPares(List<Integer> numeros) {
        List<Integer> resultado = new ArrayList<>();
        //se recoje en la lista solo los numeros pares
        System.out.println("\nLos numeros pares son");
        for (Integer numero : numeros) {
            if (numero % 2 == 0) {
                resultado.add(numero);

            }
        }
        return resultado;
    }

    private List<Integer> elevarAlCuadrado(List<Integer> numeros) {
        List<Integer> resultado = new ArrayList<>();
        System.out.println("\nEl cuadrado de los numeros");
        for (Integer numero : numeros) {

            resultado.add(numero * numero);

        }
        return resultado;

    }

    private List<Integer> mostrarLista(List<Integer> numeros) {
        System.out.println("\nImpresion por pantallas");
        for (Integer numero : numeros) {
            System.out.println(numero);
        }
        return numeros;
    }

    private int sumarLista(List<Integer> numeros) {
        int total = 0;
        System.out.println("La suma de los numeros cuadrados es");
        for (Integer numero : numeros) {
            total += numero;
        }
        return total;
    }
}
