
package herencia;


public class Nutria extends Animal{

    public Nutria(String nombre, int id, int edad) {
        super(nombre, id, edad);
    }

    @Override//hace referecia que vamos a trnscribir un metodo de la clase padre
    public void comer() {
        System.out.println("La perro come peses");
        System.out.println("Su nombre es: "+nombre);
        System.out.println("Su id es: "+id);
        System.out.println("Su año es "+edad);
    }
    
    
}
