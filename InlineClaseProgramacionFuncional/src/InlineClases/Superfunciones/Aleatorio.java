
package InlineClases.Superfunciones;

import SuperFuncionesClases.Interfaces.Proveedor;
import java.util.Random;

public class Aleatorio implements Proveedor{
    Random Random = new Random();
    
    @Override
    public Integer obtener() {
       return Random.nextInt(1000);
        
    }
    
}
