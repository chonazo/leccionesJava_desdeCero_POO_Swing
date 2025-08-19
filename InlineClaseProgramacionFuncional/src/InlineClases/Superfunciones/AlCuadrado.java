
package InlineClases.Superfunciones;

import SuperFuncionesClases.Interfaces.Funcion;

public class AlCuadrado implements Funcion{

    @Override
    public Integer aplicar(Integer valor) {
      return valor * valor;
    }
    
}
