package InlineClases.MainClases;

import InlineClases.Interfaces.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        Main main = new Main();
    }

    public Main() {
        //crear lista de enteros
        List<Integer> numeros = Superfunciones.proveer(10, new Proveedor<>() {

            Random Random = new Random();

            @Override
            public Integer obtener() {

                return Random.nextInt(10);
            }
        });
        System.out.println("Lista de numeros ");
        System.out.println(numeros);

        //lista solo pares
        // List<Integer> pares = filtrarPares(numeros);
        List<Integer> filtrados = Superfunciones.filtrar(numeros, new Predicado<>(){
            @Override
            public boolean test(Integer valor) {

                return valor % 2 == 0;

            }
        });
        System.out.println("Superfunciones Par e Impar");
        System.out.println(filtrados);
        List<Integer> Impares = Superfunciones.filtrar(numeros, new Predicado<>() {
            @Override
            public boolean test(Integer valor) {

                return valor % 2 != 0;
            }
        });
        System.out.println(Impares);

        //pasar al cuadrado
        List<Integer> cuadrados = Superfunciones.transformar(filtrados, new Funcion<Integer, Integer>() {
            @Override
            public Integer aplicar(Integer valor) {
                return valor * valor;

            }
        });
        System.out.println("Cuadrados de numeros pares");
        System.out.println(cuadrados);

        //pasar al cubo
        List<Integer> cubo = Superfunciones.transformar(Impares, new Funcion<Integer, Integer>() {
            @Override
            public Integer aplicar(Integer valor) {

                return valor * valor * valor;
            }
        });
        System.out.println("Cubos de los numeros impares");
        System.out.println(cubo);

        //Obtener cada numero convertido en cadena
        List<String> convertidosEnCadena = Superfunciones.transformar(Impares, new Funcion<Integer, String>() {
            @Override
            public String aplicar(Integer valor) {

                return "Valor: " + valor;
            }
        });
        System.out.println(convertidosEnCadena);
        
        //mostrar lista de cuadrados en pantalla con retorno
        System.out.println("Impresion en pantalla de los cuadrados con retornos");
        List<Integer> mostrados = Superfunciones.actuar(cuadrados, new Consumidor<>() {
            @Override
            public void aceptar(Integer valor) {
                System.out.println(valor);
            }
        });

        //mostrar lista de cuadrados en pantalla sin retorno
        System.out.println("Impresion en pantalla de los cubo sin retornos solo void");
        Superfunciones.consumir(cubo, new Consumidor<>() {

            @Override
            public void aceptar(Integer valor) {
                System.out.println(valor);
            }
        });
        
        int total = Superfunciones.reducir(Impares, 0, new OperadorBinario<>() {
            @Override
            public Integer aplicar(Integer valor1, Integer valor2) {
                return valor1 + valor2;

            }
        });
        System.out.println("Reduccion " + total);
    }

    
    
    
    
    
    
    
    
    
    
    
    
}
