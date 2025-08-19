package perimetroyareaheron;

public class Heron {

    public float calcularLeyHeron(float a, float b, float c) {
      
       float sP = (a +b +c)/2;
       float resultado = (float) Math.sqrt(sP* (sP - a) * (sP - b) * (sP - c));

        return resultado;

    }
}
