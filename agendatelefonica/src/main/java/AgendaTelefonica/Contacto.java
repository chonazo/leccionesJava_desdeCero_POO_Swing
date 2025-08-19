package AgendaTelefonica;

import java.io.Serializable;
import java.util.Objects;

public class Contacto implements Serializable{
    
 private static final long serialVersionUID = -1L;
 
    private String nombre;
    private int telefono;

    public Contacto(String nombre, int telefono) {
        this.nombre = nombre;
        this.telefono = telefono;

    }

    public Contacto(String nombre) {
        this.nombre = nombre;
        this.telefono = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public boolean equals(Contacto contacto) {
        if (nombre.trim().equals(contacto.getNombre().trim())) {
            return true;
        }
        return false;

    }

    @Override
    public String toString() {
        return "\nnombre: " + nombre + ", telefono: " + telefono + "\n";
    }

}
