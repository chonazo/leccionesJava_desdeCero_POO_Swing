package Polimorfismo;

public class Perro extends Animal {

    public Perro(String nombre, int edad, int tamaño) {
        super(nombre, edad, tamaño);
    }

    @Override
    public void realizarSonido() {
        System.out.println("el perro se llama " + nombre + " tiene " + edad + " años y mide " + tamaño);
        System.out.println(" El perro ladra");
    }

}
