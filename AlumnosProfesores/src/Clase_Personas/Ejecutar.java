package Clase_Personas;

public class Ejecutar {

    public static void main(String[] args) {
        //Creamos el objeto
        Aula aula = new Aula();

        //Indicamos si se puede dar la clase
        if (aula.darClases()) {
            aula.notas();
        }
    }

}
