package proyecto1;

public class Rrhh {

    private String nombreEmpleado, apellidoEmpleado, seccion;
    private int id;
    private float sueldo;
    private int i = 1;

    public Rrhh(String nombreEmpleado, String apellidoEmpleado, String seccion, int id, float sueldo) {
        this.nombreEmpleado = nombreEmpleado;
        this.apellidoEmpleado = apellidoEmpleado;
        this.seccion = seccion;
        this.id = i++;
        this.sueldo = sueldo;

    }

    public String getNombreEmpleado() {
        return nombreEmpleado;
    }

    public String getApellidoEmpleado() {
        return apellidoEmpleado;
    }

    public String getSeccion() {
        return seccion;
    }

    public int getId() {
        return id;
    }

    public int getI() {
        return i;
    }

    public float getSueldo() {

        return sueldo;
    }

    public void setSueldo(float aumento) {
        sueldo +=aumento;

    }

}
