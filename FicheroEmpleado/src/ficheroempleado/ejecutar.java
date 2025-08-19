package ficheroempleado;

public class ejecutar {

    public static void main(String[] args) {

        Empleado empleado1 = new Empleado("Jorge Ibar", 85000, 1990, 12, 17);
        Empleado empleado2 = new Empleado("Richard Lopez", 95000, 1995, 06, 02);
        Empleado empleado3 = new Empleado("Niko Confucio", 105000, 2002, 03, 15);

        empleado1.setSueldo(5);
        empleado2.setSueldo(5);
        empleado2.setSueldo(5);

        System.out.println("El Nombre de empleado : " + empleado1.getNombre() + " con sueldo: " + empleado1.getSueldo()
                + " fue contratado en la fecha: " + empleado1.getAltaContrato());
        
        System.out.println("El Nombre de empleado : " + empleado2.getNombre() + " con sueldo: " + empleado2.getSueldo()
                + " fue contratado en la fecha: " + empleado2.getAltaContrato());
        
        System.out.println("El Nombre de empleado : " + empleado3.getNombre() + " con sueldo: " + empleado3.getSueldo()
                + " fue contratado en la fecha: " + empleado3.getAltaContrato());

    }

}
