package POO_Libros;

public class Ejecutar {

    public static void main(String[] args) {
        Libro libro1 = new Libro(123458, "Tu mama", "Pepe Lagarto", 1870);
        Libro libro2 = new Libro(852369, "Tu hermana", "Tu chonga", 1978);

        System.out.println(libro1.toString());
        System.out.println(libro2.toString());

        if (libro1.getNumPaginas() > libro2.getNumPaginas()) {

            System.out.println("Libro 1 es mayor que libro 2");
        } else {

            System.out.println("Libro 2 es mayor que libro 1");
        }

    }

}
