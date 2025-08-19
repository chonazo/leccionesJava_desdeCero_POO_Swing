//Herencia y abstraccion
package gestion_empleados_poo;

public abstract class Empleado {
    //crreamos atributos

    private String nombre;
    private int edad;
    private double salario;
    //creamos la constante plus
    public final double plus = 300;

    public Empleado(String nombre, int edad, double salario) {
        this.nombre = nombre;
        this.edad = edad;
        this.salario = salario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    @Override
    public String toString() {
        return "\nNombre: " + nombre + "\nedad: " + edad + "\nsalario: " + salario;
    }

    //el metodo se implementa en sus clases hijas
    public abstract boolean plus();

}
