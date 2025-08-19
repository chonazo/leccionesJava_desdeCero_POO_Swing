package controldeelectrodomiestico;

public class Electrodomestico {

    //asignamos valores por defecto
    protected final static String COLOR_DEFECTO = "blanco";
    protected final static char CONSUMO_ENERGETICO_DEFECTO = 'F';
    protected final static double PRECIO_BASE_DEFECTO = 100;
    protected final static double PESO_DEFECTO = 5;

    //creamos atributos
    protected String color;
    protected char consumoEnergetico;
    protected double precioBase;
    protected double peso;

    //creamos metodo comprobar el color
    private void comprobarColor(String color) {
        String colores[] = {"blanco", "azul", "negro", "rojo", "gris"};
        boolean encontrado = false;
        //guardamos los diferentes colores en un arreglo
        /*la variable encontrado tiene por defecto false, entonces le decimos que colores en la 
         posicion en que este, si lo que le pasamos por parametro, los colores es igual al los
       colores del vector cambie su valor a true.
         */
        for (int i = 0; i < colores.length && !encontrado; i++) {
            if (colores[i].equals(color)) {
                encontrado = true;
            }
        }
        /*si encontrado es true entonces el color que ingresamos por parametro es igual
        al color del atributo, si encontrado es false o sea no es del color guardado en 
        el vector entonces el atributo color sera igua al color por defecto que es blanco*/

        if (encontrado) {
            this.color = color;
        } else {
            this.color = COLOR_DEFECTO;
        }
    }

    //metodo para comprobar consumo energetico
    public final void comprobarConsumoEnergetico(char consumoEnergetico) {
        if (consumoEnergetico >= 65 && consumoEnergetico <= 70) {
            this.consumoEnergetico = consumoEnergetico;
        } else {
            this.consumoEnergetico = CONSUMO_ENERGETICO_DEFECTO;
        }
    }

    public String getColor() {
        return color;
    }

    public char getConsumoEnergetico() {
        return consumoEnergetico;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public double getPeso() {
        return peso;
    }
//metodo para obtener precio final

    public double obtenerPrecioFinal() {
        double plus = 0;
        switch (consumoEnergetico) {
            case 'A':
                plus += 100;
                break;
            case 'B':
                plus += 80;
                break;
            case 'C':
                plus += 60;
                break;
            case 'D':
                plus += 50;
                break;
            case 'E':
                plus += 30;
                break;
            case 'F':
                plus += 10;
                break;
        }
        if (peso >= 0 && peso <= 19) {
            plus += 10;
        } else if (peso >= 20 && peso <= 49) {
            plus += 50;
        } else if (peso >= 50 && peso <= 79) {
            plus += 80;
        } else if (peso >= 80) {
            plus += 100;
        }
        return precioBase + plus;
    }

    public Electrodomestico(String color, char consumoEnergetico, double precioBase, double peso) {
        this.precioBase = precioBase;
        this.peso = peso;
        comprobarColor(color);
        comprobarConsumoEnergetico(consumoEnergetico);
    }
}
