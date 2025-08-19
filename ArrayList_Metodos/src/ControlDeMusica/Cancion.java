/*Clase Cancion
nombre (largo minimo 2 caracteres)
duracion (mayor a 1 m)
envivo(true, false )
interprete (Persona)
 */
package ControlDeMusica;

public class Cancion {

    private String nombre;
    private double duracion;
    private boolean enVivo;
    private Persona interprete;

    public Cancion() {
    }

    public Cancion(String nombre, double duracion, boolean enVivo, Persona interprete) {
        this.setNombre(nombre);
        this.setDuracion(duracion);
        this.setEnVivo(enVivo);
        this.interprete = interprete;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre.length() >= 2) {
            this.nombre = nombre;
        } else {
            System.out.println("El nombre de la cancion debe ser minimo de 2 caracteres");
        }
    }

    public double getDuracion() {
        return duracion;
    }

    public void setDuracion(double duracion) {
        if (duracion >= 60) {
            this.duracion = duracion;
        } else {
            System.out.println("La duracion de la musica debe ser mayor a 60 s");
        }

    }

    public boolean isEnVivo() {
        return enVivo;
    }

    public void setEnVivo(boolean enVivo) {
        
        if (enVivo == true && enVivo) {
            System.out.println("La cancion es en vivo");
        } else {
            System.out.println("La cancion no es en vivo");
        }

    }

    public Persona getInterprete() {
        return interprete;
    }

    public void setInterprete(Persona interprete) {
        this.interprete = interprete;
    }

    public void Cancion() {
        System.out.println("Nombre de la cancion: " + this.getNombre());
        System.out.println("Duracion de la cancion: " + this.getDuracion());
        System.out.println("Grabacion de la musica: " + this.isEnVivo());
        System.out.println("El interprete es: " + this.getInterprete().toString());

    }

    public String nombreCancionInterprete() {
        return "Nombre de la cancion e interprete: " + this.getNombre() + "-" + this.getInterprete().getNombre();
    }

    public void mostrarDuracion() {
        if (this.getDuracion() < 70) {
            System.out.println("Categoria corta");
        } else if (this.getDuracion() >= 70 && this.getDuracion() <= 200) {
            System.out.println("Categoria media");
        } else {
            System.out.println("Categoria larga");
        }
    }

}
