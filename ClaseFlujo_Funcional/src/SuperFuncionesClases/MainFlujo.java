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

public class MainFlujo {

    public static void main(String[] args) {
        MainFlujo main = new MainFlujo();
    }

    public MainFlujo() {

        Integer total
                = Flujo.proveer(10, new Proveedor<Integer>() {
                    Random Random = new Random();

                    @Override
                    public Integer obtener() {

                        return Random.nextInt(10);
                    }
                }).filtrar(new Predicado<>() {
                    @Override
                    public boolean test(Integer valor) {
                        return valor % 2 == 0;
                    }
                }).transformar(new OperadorUniario<>() {
                    @Override
                    public Integer aplicar(Integer valor) {
                        return valor * valor;
                    }
                }).actuar(new Consumidor<>() {
                    @Override
                    public void aceptar(Integer valor) {
                        System.out.println(valor);
                    }
                }).reducir(0, new OperadorBinario<>() {
                    @Override
                    public Integer aplicar(Integer valor1, Integer valor2) {
                        return valor1 + valor2;
                    }
                });
        System.out.println("Reduccion: " + total);
    }

}
