package InlineClases.MainClases;

import SuperFuncionesClases.Interfaces.Consumidor;
import SuperFuncionesClases.Interfaces.Funcion;
import SuperFuncionesClases.Interfaces.FuncionBinaria;
import SuperFuncionesClases.Interfaces.Predicado;
import SuperFuncionesClases.Interfaces.Proveedor;
import java.util.ArrayList;
import java.util.List;

public class Superfunciones {

    public static List<Integer> filtrar(List<Integer> valores, Predicado predicado) {
        List<Integer> resultado = new ArrayList<Integer>();
        for (Integer valor : valores) {
            if (predicado.test(valor)) {
                resultado.add(valor);
            }
        }

        return resultado;
    }

    public static List<Integer> proveer(int size, Proveedor proveedor) {
        List<Integer> resultado = new ArrayList<Integer>();

        for (int i = 0; i < size; i++) {
            resultado.add(proveedor.obtener());
        }
        return resultado;
    }

    public static List<Integer> transformar(List<Integer> valores, Funcion funcion) {
        List<Integer> resultado = new ArrayList<Integer>();
        for (Integer valor : valores) {
            resultado.add(funcion.aplicar(valor));
        }
        return resultado;
    }

    public static List<Integer> actuar(List<Integer> valores, Consumidor consumidor) {
        for (Integer valor : valores) {
            consumidor.aceptar(valor);
        }
        return valores;
    }

    public static void consumir(List<Integer> valores, Consumidor consumidor) {
        for (Integer valor : valores) {
            consumidor.aceptar(valor);
        }

    }

    public static Integer reducir(List<Integer> valores, int identidad, FuncionBinaria funcionbinaria) {
        int total = identidad;
        for (Integer numero : valores) {
            total = funcionbinaria.aplicar(total, numero);
        }
        return total;
    }

}
