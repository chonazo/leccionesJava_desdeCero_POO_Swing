
package SuperFuncionesClases.Clases;

import SuperFuncionesClases.Interfaces.Proveedor;
import java.util.Random;

public class Naturales implements Proveedor{
    public static int next = 0;
    
    @Override
    public Integer obtener() {
       return next++;
        
    }
    
}
