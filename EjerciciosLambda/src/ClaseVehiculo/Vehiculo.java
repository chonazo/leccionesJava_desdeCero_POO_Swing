
package ClaseVehiculo;

public class Vehiculo {
    private String matricula;
    private Modelo modelo;
    private int kilometro;

    public Vehiculo(String matricula, Modelo modelo, int kilometro) {
        this.matricula = matricula;
        this.modelo = modelo;
        this.kilometro = kilometro;
    }

    public Vehiculo() {
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public Modelo getModelo() {
        return modelo;
    }

    public void setModelo(Modelo modelo) {
        this.modelo = modelo;
    }

    public int getKilometro() {
        return kilometro;
    }

    public void setKilometro(int kilometro) {
        this.kilometro = kilometro;
    }

    @Override
    public String toString() {
        return "\nmatricula= " + matricula + "\nmodelo= " + modelo + "\nkilometro= " + kilometro;
    }
    
}
