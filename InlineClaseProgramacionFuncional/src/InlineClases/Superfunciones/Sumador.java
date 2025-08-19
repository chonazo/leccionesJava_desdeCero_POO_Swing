
package InlineClases.Superfunciones;

import SuperFuncionesClases.Interfaces.FuncionBinaria;

public class Sumador implements FuncionBinaria{

    @Override
    public int aplicar(int valor1, int valor2) {
        return valor1 + valor2;
    }
    
}
