
package InlineClases.Superfunciones;

import SuperFuncionesClases.Interfaces.Predicado;

public class SoloImpares implements Predicado{

    @Override
    public boolean test(Integer valor) {
        return valor % 2 != 0;
    }
    
}
