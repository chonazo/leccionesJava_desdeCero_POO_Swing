package IntroduccionRecursividad;

public class Recursividad {

    public void AumentoRecursivo(int x) {

        if (x <= 5) {
            System.out.println(x);
            AumentoRecursivo(x + 1);
        }

    }
}
