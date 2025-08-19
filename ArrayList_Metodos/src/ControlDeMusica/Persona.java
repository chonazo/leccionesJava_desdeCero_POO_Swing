
/* Clase Persona
 nombre
edad entre 5 y 90 años
sexo 'M' o 'F'
 */
package ControlDeMusica;

public class Persona {

    private String nombre;
    private int edad;
    private char sexo;

    public Persona() {
    }

    public Persona(String nombre, int edad, char sexo) {
        this.nombre = nombre;
        this.setEdad(edad);
        this.setSexo(sexo);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        
        this.edad = edad;
           if (edad >= 5 && edad <= 90) {
                

            } else {

                System.out.println("La edad debe ser entre 5 y 90 año");
                System.out.println("vuelva a intentarlo");

            }
        
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        String sex = Character.toString(sexo);

        if (sex.equalsIgnoreCase("f") || sex.equalsIgnoreCase("m")) {
            this.sexo = sexo;
        } else {
            System.out.println("Los sexos deben ser 'M' o 'F' ");
        }

    }

    @Override
    public String toString() {
        return "nombre: " + nombre + ", edad: " + edad + ", sexo: " + sexo;
    }

}
