package gestion_empleados_poo;

public class Comercial extends Empleado {

    private double comision;

    public Comercial(double comision, String nombre, int edad, double salario) {
        super(nombre, edad, salario);
        this.comision = comision;
    }

    public double getComision() {
        return comision;
    }

    public void setComision(double comision) {
        this.comision = comision;
    }

    @Override
    public String toString() {
        System.out.println(super.toString()); 
        return "\ncomision: " + comision;
    }

    @Override
    public boolean plus() {
        //si tiene mas de 30 años  y cobra una comision de mas de 200
        if (super.getEdad() > 30 && this.comision > 200) {//con super llamamos al metodo getEdad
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
