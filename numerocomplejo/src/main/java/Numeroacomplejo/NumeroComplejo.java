package Numeroacomplejo;

public class NumeroComplejo {
//definimos los atributos
    private double parteReal, parteImaginario;

    public NumeroComplejo(double parteReal, double parteImaginario) {
        this.parteReal = parteReal;
        this.parteImaginario = parteImaginario;
    }
    //el metodo getter nos va retornar los rsultados de las operaciones 
    //tambien vos va servir para que con un parametro en los metodos para ser 
    //llamado y usarlos en este caso como un tercer y cuarto parametro
    public double getParteReal() {
        return parteReal;
    }

    public double getParteImaginario() {
        return parteImaginario;
    }

    /* parteReal = a
   parteImaginario = ai
   numero.getparteReal = b
   numero.getParteImaginario = bi
 */
    
    
    //La suma de dos numeros complejos es igual a NC= (a+b)+(ai+bi)
    //el resultado de el (primer numero mas el segundo numero) + el resultado de el (primerNumero imaginario + el segungoNumero imaginario )
    
    
    public NumeroComplejo calcularSuma(NumeroComplejo numero) {//con el parametro numero de la clase NumeroComplejo llamamos a los getter para un tercer y cueto numero

        NumeroComplejo suma = new NumeroComplejo(parteReal + numero.getParteImaginario(), parteImaginario + numero.getParteImaginario());
        return suma;

    }

    //La multiplicacion de numeros complejos es de la sgte manera (a*b - ai*bi) + (a*bi + b*ai )()
    public NumeroComplejo calcularProducto(NumeroComplejo numero) {

        NumeroComplejo multiplicacion = new NumeroComplejo((parteReal * numero.parteImaginario - parteImaginario * numero.getParteImaginario()), (parteReal * numero.getParteImaginario() + numero.getParteReal() * parteImaginario));

        return multiplicacion;
    }

    public boolean comprobarIgualdad(NumeroComplejo numero) {
        if (parteReal == getParteReal() && parteImaginario == getParteImaginario()) {
            return true;
        } else {
            return false;
        }
    }

    public NumeroComplejo multiplicarPorEntero(int numero) {

        NumeroComplejo multiplicacion = new NumeroComplejo(parteReal * numero, parteImaginario * numero);

        return multiplicacion;

    }
}
