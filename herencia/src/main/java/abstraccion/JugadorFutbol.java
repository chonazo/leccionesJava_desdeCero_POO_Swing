package abstraccion;

public class JugadorFutbol extends Jugador {

    public JugadorFutbol(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void jugar() {
        System.out.println("El jugador de futbol se llama: " + nombre + " y tiene: " + edad + " años");
    }

}
