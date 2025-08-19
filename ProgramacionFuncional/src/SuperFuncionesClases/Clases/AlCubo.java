
package SuperFuncionesClases.Clases;

import SuperFuncionesClases.Interfaces.Funcion;

public class AlCubo implements Funcion{

    @Override
    public Integer aplicar(Integer valor) {
        return valor * valor * valor;
        
    }
    
}
