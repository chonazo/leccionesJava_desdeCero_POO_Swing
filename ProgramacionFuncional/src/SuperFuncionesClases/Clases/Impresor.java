
package SuperFuncionesClases.Clases;

import SuperFuncionesClases.Interfaces.Consumidor;

public class Impresor implements Consumidor{

    @Override
    public void aceptar(Integer valor) {
        System.out.println(valor);
        
    }
    
}
