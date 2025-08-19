
package herencia;


public class Perro extends Animal{
    
    public Perro(String nombre, int id, int edad) {
        super(nombre, id, edad);
    }

    @Override
    public void comer() {
        System.out.println("El perro como Purina");
        System.out.println("Su nombre es: "+nombre);
        System.out.println("Su id es: "+id);
        System.out.println("Su año es "+edad);
    }
    
    
}
