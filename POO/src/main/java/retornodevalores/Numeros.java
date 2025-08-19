package retornodevalores;

public class Numeros {

    public int CalcularMayor(int a, int b, int c) {
        int mayorValor;
    //si el pimer valor que es a es mayor que b y c (mayorValor es igual a) define a como el mayor valor
        if (a > b && a > c) {
            mayorValor = a;
            //si el segundo valor que es b es mayor que c (mayorValor es igual b) define b como el mayor valor
        } else if (b > c) {
            mayorValor = b;
            //si el tercer valor que es c es mayor que b (mayorValor es igual c) define c como el mayor valor
        } else {
            mayorValor = c;
        }
        // segun el numero ingresado en la clase main me retornara ma variable mayorValor que contiene al numero 
        // de mayor valor de los tres..
        return mayorValor;
    }

    public int CalcularMenor(int a, int b, int c) {
        int menorValor;
        //si el pimer valor que es a es menor que b y c (menorValor es igual a) define a como el menor valor
        if (a < b && a < c) {
            menorValor = a;
            //si el segundo valor que es b es menor que c (menorValor es igual b) define b como el menor valor
        } else if (b < c) {
            menorValor = b;
            //si el tercer valor que es c es menor que b (menorValor es igual c) define c como el menor valor
        } else {
            menorValor = c;
        }
        // segun el numero ingresado en la clase main me retornara la variable menorValor que contiene el numero 
        // de menor valor de los tres..
        return menorValor;
    }
}


