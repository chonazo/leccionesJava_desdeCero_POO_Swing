package Lista_Comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestEmpleado {

    public static void main(String[] args) {

        List<Empleado> listasDeEmpleados = new ArrayList<>();
        listasDeEmpleados.add(new Empleado("Jorge", "Pesoa", "Paraguay", 25, 5000));
        listasDeEmpleados.add(new Empleado("Pele", "Garrincha", "Brasil", 20, 3000));
        listasDeEmpleados.add(new Empleado("Lelo", "Pecas", "Mexico", 18, 1000));
        listasDeEmpleados.add(new Empleado("Kiko", "Lopez", "Bolivia", 35, 2000));

        // para ordenar por nombre
        Collections.sort(listasDeEmpleados, new ComparatorEmpleado());

        for (Empleado empleado : listasDeEmpleados) {
            System.out.println("");
            System.out.println("Nombre: " + empleado.getNombre());
            System.out.println("Apellido: " + empleado.getApellido());
            System.out.println("Origen: " + empleado.getPais());
            System.out.println("Edad: " + empleado.getEdad());
            System.out.println("Sueldo: " + empleado.getSueldo());
        }
    }

}
