package ficheroempleado;

import java.util.Date;
import java.util.GregorianCalendar;

public class Empleado {

    private String nombre;
    private double sueldo;
    private Date altaContrato;

    public Empleado(String nom, double sue, int año, int mes, int dia) {
        nombre = nom;
        sueldo = sue;
        
        GregorianCalendar calendario = new GregorianCalendar(año, mes -1 , dia);
        altaContrato = calendario.getTime();
        

    }

    public String getNombre() {
        return nombre;
    }

    public double getSueldo() {
        return sueldo;
    }

    public Date getAltaContrato() {
        return altaContrato;
    }

    public void setSueldo(double porcentaje) {
        double aumento = sueldo*porcentaje/100;
        sueldo += aumento; 
    }

    
    
}
