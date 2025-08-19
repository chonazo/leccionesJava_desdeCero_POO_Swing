package creaciondemetodos;

public class Saludar {

    public void Saludar() {
        System.out.println("Hola me llamo pepe, mucho gusto...");
    }

    public void Despedir() {
        System.out.println("Adios nos vemos pronto..");
    }

    public static void main(String[] args) {

        Saludar saludo = new Saludar();
        saludo.Saludar();
        saludo.Despedir();
       
    }

}
