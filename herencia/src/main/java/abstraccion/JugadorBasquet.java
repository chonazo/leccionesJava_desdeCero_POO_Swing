package abstraccion;

public class JugadorBasquet extends Jugador {

    public JugadorBasquet(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void jugar() {
        System.out.println("El jugador de basquet se llama: " + nombre + " y tiene: " + edad + " años");
    }

}
