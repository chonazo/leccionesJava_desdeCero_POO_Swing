
package parametrosyargumentos;

public class Persona {
    public void comprobarEdad(String nombre, int edad, float altura){
        if (edad >= 18){
            System.out.println("El ciudadano con nombre " +nombre+ " es mayor de edad" );
            System.out.println("Su edad es de " +edad+ " años y tiene una altura de " + altura + " mtrs.");
        }else{
            System.out.println("El ciudadano con nombre " +nombre+ " no es mayor de edad");
            System.out.println("Su edad es de " +edad+ " años y tiene una altura de " + altura+ " mtrs.");
        }
        
    }
}
