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
            Random Random = new Random();
        Integer total = //new Flujo<Integer>(List.of(1,2,3,4,5,6,7,8)) forma manual  
                /*Flujo.proveer(10, new Proveedor<Integer>() {
                    Random Random = new Random();
                    @Override
                    public Integer obtener() {
                        return Random.nextInt(10);
                    }
                } forma automatica*/
                
                /*forma Lambda largo
                Flujo.proveer(10, () -> {
                   Random Random = new Random();
                   return Random.nextInt(10);
                })*/
                Flujo.proveer(10, () -> Random.nextInt(10))//forma reducida
                .filtrar(
                //Expresion Lambda
                //(Integer valor)->{ modo extendido
                //(valor)->{ modo reduicido
                //valor ->{return valor % 2 == 0;} sin parentesis reducido 
                valor -> valor % 2 == 0) //modo final lambda
                .transformar(valor -> valor * valor)
                .actuar(valor -> System.out.println(valor))
                .reducir(0, (valor1, valor2) -> valor1 + valor2);
                System.out.println("Reduccion: " + total);
    }

}
