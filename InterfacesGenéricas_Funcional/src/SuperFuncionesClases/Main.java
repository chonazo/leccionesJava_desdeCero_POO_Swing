package SuperFuncionesClases;

import InlineClases.Interfaces.Consumidor;
import InlineClases.Interfaces.Funcion;
import InlineClases.Interfaces.FuncionBinaria;
import InlineClases.Interfaces.OperadorBinario;
import InlineClases.Interfaces.OperadorUniario;
import InlineClases.Interfaces.Predicado;
import InlineClases.Interfaces.Proveedor;
import java.util.List;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        Main main = new Main();
    }

    public Main() {
        //1.crear lista de enteros
        List<Integer> numeros = Superfunciones.proveer(10, new Proveedor<>() {
            Random Random = new Random();

            @Override
            public Integer obtener() {

                return Random.nextInt(10);
            }
        });
        System.out.println(numeros);

        //2.lista solo pares
        // List<Integer> pares = filtrarPares(numeros);
        List<Integer> filtrados = Superfunciones.filtrar(numeros, new Predicado<>() {
            @Override
            public boolean test(Integer valor) {
                return valor % 2 == 0;
            }
        });
        System.out.println(filtrados);

        //3.a - cubos y cuadrados
        List<Integer> transformados = Superfunciones.transformar(filtrados, new OperadorUniario<>() {
            @Override
            public Integer aplicar(Integer valor) {
                return valor * valor;
            }
        });
        System.out.println(transformados);

        //3.b - Obtener cada numero convertido en cadena
        List<String> convertidosEnCadena = Superfunciones.transformar(filtrados, new Funcion<Integer, String>() {
            @Override
            public String aplicar(Integer valor) {
                return "Valor: " + valor;
            }
        });

        Consumidor<Integer> impresor = new Consumidor<>() {
            @Override
            public void aceptar(Integer valor) {
                System.out.println(valor);
            }
        };
        System.out.println(convertidosEnCadena);

        //4.a - mostrar cada cuadro por pantalla y retornar lista
        List<Integer> actuados = Superfunciones.actuar(transformados, impresor);
        //4.b - mostrar cada cuadro por pantalla y no retorna nada
        Superfunciones.consumir(transformados, impresor);

        //5. obtener la sumar los cuadrados
        Integer total = Superfunciones.reducir(actuados, 0, new OperadorBinario<>() {
            @Override
            public Integer aplicar(Integer valor1, Integer valor2) {
                return valor1 + valor2;
            }
        });
        System.out.println("Reduccion: " + total);
    }

}
