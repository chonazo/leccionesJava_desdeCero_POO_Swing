package SumaNumerosAnteriores;

public class SumaAnterioresRecursivo {

    public int Suma(int x) {
        
        int suma;

        if (x > 0) {

            suma = x + Suma(x - 1);

        } else {

            return 0;
        }

        return suma;
    }
}
