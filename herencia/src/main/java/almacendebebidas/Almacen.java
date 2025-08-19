package almacendebebidas;

public class Almacen {

    private Bebida estanteria[][];
//con este metodo constructor vamos a darle tamaño a la matriz

    public Almacen(int filas, int columnas) {
        estanteria = new Bebida[filas][columnas];
    }

    //con este metodo constructor ya definimos la matriz con tamaño 5 filas y 5 columnas
    public Almacen() {
        estanteria = new Bebida[5][5];
    }

    /* El objeto bebida pertenece a la clase Bebida o sea toda la informacion que metamos 
     gracias a los atributos de clase Bebida que son, id, cantidad, precio y marca van a
     ser agregadas en una matriz*/
    public void agregarBebida(Bebida bebida) {

        /* Vamos crear ina variable de tipo boolean llamado encontrado = false
         con el for le indicamos que recorra la matriz y si encuentra un lugar basio 
         nos permita agregar mas valores en este caso bebida*/
        boolean encontrado = false;
        for (int i = 0; i < estanteria.length && !encontrado; i++) {
            for (int j = 0; j < estanteria[0].length && !encontrado; j++) {
                if (estanteria[i][j] == null) {
                    estanteria[i][j] = bebida;
                    encontrado = true;//si encontrado que (ahora es true) sale del bucle....
                }

            }
        }
        /* Si encontrado que ahora es true o sea se ha agregado una bebida que me
            imprima Bebida añadida, por el contrario si encontrado no retorno true,
            que me imprima No se ha podido añladir la bebida*/

        if (encontrado) {
            System.out.println("Bebida añadida");
        } else {
            System.out.println("No se ha podido añladir la bebida");
        }
    }

    //Vamos a crear un metodo para calcular el precio de las bebidas
    public double calcularPrecioBebidas() {
        double precioTotal = 0;

        /* Con el for indicamos que recorra la matriz y condicionamos que si estanteria
           en la posicion en que este no esta vacia pues entonces hay una bebida cargada
           y su precion en la posicion que este se guarde y se sume en precioTotal y me
           retorne ese valor*/
        for (int i = 0; i < estanteria.length; i++) {
            for (int j = 0; j < estanteria[0].length; j++) {
                if (estanteria[i][j] != null) {
                    precioTotal += estanteria[i][j].getPrecio();
                }
            }
        }
        return precioTotal;
    }

    //metodo para mostrar bebidas
    public void mostrarBebidas() {
        for (int i = 0; i < estanteria.length; i++) {
            for (int j = 0; j < estanteria[0].length; j++) {
                if (estanteria[i][j] != null) {
                    System.out.println("\nFila: " + i + " - Columna: " + j + "\nBEbida: " + estanteria[i][j].toString());
                }
            }
        }
    }

    //metodo para eliminar bebida segun du id
    public void eliminarBebida(int id) {
        boolean encontrado = false;
        for (int i = 0; i < estanteria.length && !encontrado; i++) {
            for (int j = 0; j < estanteria[0].length && !encontrado; j++) {
                if (estanteria[i][j] != null) {
                    // aqui indicamos que si en la matriz esta el id de la bebida lo borramos
                    if (estanteria[i][j].getId() == id) {
                        estanteria[i][j] = null;//aqui elminamos valor
                        encontrado = true;
                    }
                }

            }
        }
        if(encontrado){
            System.out.println("");
            System.out.println("Bebida Eliminada");
        }
        else{
            System.out.println("");
            System.out.println("No se ha pidido eliminar la bebida");
        }

    }

}
