
package Interfaces_poo;

public class MusicoEstudiante implements Musico, Estudiante{

    @Override
    public void tocarMusica() {
        System.out.println("Toco musica y cantando");
    }

    @Override
    public void estudiar() {
        System.out.println("Estoy estudiando Informatica");
    }

    @Override
    public void hablar() {
        System.out.println("estoy hablando");
    }
    
}
