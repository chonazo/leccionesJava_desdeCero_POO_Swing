
package SuperFuncionesClases.Clases;

import SuperFuncionesClases.Interfaces.Predicado;

public class SoloPares implements Predicado{

    @Override
    public boolean test(Integer valor) {
        return valor % 2 == 0;
    }
    
}
