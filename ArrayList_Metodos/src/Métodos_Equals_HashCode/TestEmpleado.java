package Métodos_Equals_HashCode;

public class TestEmpleado {

    public static void main(String[] args) {
        Empleado empleado1 = new Empleado("Jorge", 15);
        Empleado empleado2 = new Empleado("Jorge", 15);

        /*  if(empleado1.equals(empleado2)){
           System.out.println("Los objetos son iguales ");
       }else{
           System.out.println("los objetos no son iguales");
       }*/
        if (empleado1.hashCode() == empleado2.hashCode()) {
            System.out.println("Los objetos son iguales ");
        } else {
            System.out.println("los objetos no son iguales");
        }

    }

}
