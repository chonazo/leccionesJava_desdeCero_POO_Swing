
package proyecto1;

import java.util.Scanner;

public class Admin extends Rrhh{
    Scanner teclado = new Scanner(System.in);
    
    public Admin(String nombreEmpleado, String apellidoEmpleado, String seccion, int id, float sueldo) {
        super(nombreEmpleado, apellidoEmpleado, seccion, id, sueldo);
        
    }
    
    public void setAumentoAdmin() {
        float aumento;
        
        System.out.print("Ingrese el aumento para administracion: ");
        aumento = teclado.nextFloat();
       
        super.setSueldo(aumento);
    }


    @Override
    public float getSueldo() {
        return super.getSueldo(); 
    }
 
    @Override
    public int getId() {
        return super.getId(); 
    }

}
