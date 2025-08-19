
package ClasePersona;

import java.time.LocalDate;

public class Persona {
    private int id;
    private String name;
    private LocalDate birthDate;

    public Persona(int id, String name, LocalDate birthDate) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    @Override
    public String toString() {
        return "Persona{" + "id= " + id + ", name= " + name + ", birthDate= " + birthDate + '}';
    }
    
    
}
