package SuperFuncionesClases;

import InlineClases.Interfaces.Consumidor;
import InlineClases.Interfaces.Funcion;
import InlineClases.Interfaces.FuncionBinaria;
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
        List<Integer> numeros = Superfunciones.proveer(10, new Proveedor() {
            Random Random = new Random();

            @Override
            public Integer obtener() {

                return Random.nextInt(10);
            }
        });
        System.out.println(numeros);

        //2.lista solo pares
        // List<Integer> pares = filtrarPares(numeros);
        List<Integer> filtrados = Superfunciones.filtrar(numeros, new Predicado() {
            @Override
            public boolean test(Integer valor) {
                return valor % 2 == 0;
            }
        });
        System.out.println(filtrados);

        //3.cubos y cuadrados
        List<Integer> transformados = Superfunciones.transformar(filtrados, new Funcion() {
            @Override
            public Integer aplicar(Integer valor) {
                return valor * valor;
            }
        });
        System.out.println(transformados);

        Consumidor impresor = new Consumidor() {
            @Override
            public void aceptar(Integer valor) {
                System.out.println(valor);
            }
        };
        //4.a - mostrar cada cuadro por pantalla y retornar lista
        List<Integer> actuados = Superfunciones.actuar(transformados, impresor);

        //4.b - mostrar cada cuadro por pantalla y no retorna nada
        Superfunciones.consumir(transformados, impresor);

        //5. obtener la sumar los cuadrados
        int total = Superfunciones.reducir(numeros, 0, new FuncionBinaria() {
            @Override
            public int aplicar(int valor1, int valor2) {
                return valor1 + valor2;
            }
        });
        System.out.println("Reduccion: " + total);
    }

}
