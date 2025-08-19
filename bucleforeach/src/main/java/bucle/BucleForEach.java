package bucle;

public class BucleForEach {

    private String nombre;
    private String apellido;
    private int edad;
    private int dni;

    public BucleForEach(String nombre, String apellido, int edad, int dni) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int getDni() {
        return dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

    public void mostrarDatos() {

        System.out.println("Nombre: " + nombre);
        System.out.println("Apellid: " + apellido);
        System.out.println("Edad: " + edad);
        System.out.println("DNI : " + dni);

    }

    public static void main(String[] args) {
        String nombres[] = new String[3];

        nombres[0] = "Jorge";
        nombres[1] = "Pedro";
        nombres[2] = "Lolo";

        for (String elemento : nombres) {
            System.out.print("[" + elemento + "]");
           
        }
      
        int numeros[] = new int[3];
        numeros[0] = 1;
        numeros[1] = 2;
        numeros[2] = 3;

        for (int elementos : numeros) {
            System.out.print("[" + elementos + "]");
            
        }
        
        //creamos un arreglo tipo BucleForEach con tamaño 4
        BucleForEach personas[] = new BucleForEach[3];
        personas[0] = new BucleForEach("Lepe", "Lelo", 15, 123456);
        personas[1] = new BucleForEach("Lepes", "Lelos", 16, 12345);
        personas[2] = new BucleForEach("Lepex", "Lelox", 15, 12345674);
        //personas[0] = new BucleForEach("Lepet", "Lelot", 15, 1234565454);

        //el orden es el sgte Nombre de la clase = objeto = nombre del arreglo
        for (BucleForEach persona : personas) {
            //llamamos al objeto y el nombre de clase mostrarDatos()
            persona.mostrarDatos();
            
        }
 
    }
}
