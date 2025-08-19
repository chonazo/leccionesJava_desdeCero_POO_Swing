package Lista_Comparator;

import java.util.Comparator;

public class ComparatorEmpleado implements Comparator<Empleado> {
    
    @Override
    public int compare(Empleado primerEmpleado, Empleado segundoEmpleado) {
       
        /*para ordenar por nombre tipo (String)
        return primerEmpleado.getNombre().compareTo(segundoEmpleado.getNombre());*/
       
        /*si el primer objeto es mayor al segundo me retorna un positivo 
        pero si el segundo es mayor al primero me retorna un negativo
        pero si son iguales me retorna un cero 0 */
        
        int respuesta = 0;
        
        if (primerEmpleado.getEdad() > segundoEmpleado.getEdad()){
            respuesta = 1; //positivo
        }else if (primerEmpleado.getEdad() < segundoEmpleado.getEdad()){
            respuesta = -1; //negativo
        }else{
            respuesta = 0; //si son iguales
        }
        
        return respuesta;
        
    }
    
}
