package gestion_empleados_poo;

public class Repartidor extends Empleado {

    private String zona;

    public Repartidor(String zona, String nombre, int edad, double salario) {
        super(nombre, edad, salario);
        this.zona = zona;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    @Override
    public String toString() {
       System.out.println(super.toString()); 
        return "\nzona: " + zona;
    }

    @Override
    public boolean plus() {
//si tiene menos de 25 y reparte zona interior 
        if (super.getEdad() < 25 && this.zona.equalsIgnoreCase("interior")) {
            double nuevoSalario = super.getSalario() + super.plus;
            super.setSalario(nuevoSalario);
            System.out.println("Al empleado " + super.getNombre() + " se ha añadido una comision de: " + super.plus);
            System.out.println("su salario actual es de: " + nuevoSalario);
            System.out.println("");
            return true;
        } else {
            System.out.println("El empleado no reune los requisitos para el plus");
            return false;
        }
    }

}
