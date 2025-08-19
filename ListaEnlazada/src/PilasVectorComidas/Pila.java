package PilasVectorComidas;

public class Pila {

    private int tope = 0;
    private int maximo;//variable para asignar tamaño final
    private String pilaComidas[];

    //este constructornos va servir para darle un tamaño a nuestra pila 
    public Pila(int max) {

        maximo = max;
        pilaComidas = new String[maximo];

    }

    public void agregarComidas(String comida) {
        if (tope < maximo) {
            pilaComidas[tope] = comida;
            tope++;
            System.out.println("\nEl dato se ha agregado correctamente");
            System.out.println("***************************************");
        } else {
            System.out.println("\nAtencion!!");
            System.out.println("La pila esta llena no se puede agregar mas datos");
            System.out.println("\n*****************************************************");
        }
    }

    public void eliminarComidas() {
        if (tope > 0) {
            System.out.println("\nEl dato ha sido eliminado");
            System.out.println("*********************************************");
            tope--;
        } else {
            System.out.println("\nAtencion!!");
            System.out.println("\nNo hay datos que eliminar");
            System.out.println("*********************************************");
        }
    }

    public boolean estaVacia() {

        if (tope <= 0) {
            return true;//la pila esta vacia
        } else {
            return false;//no esta vacia
        }

    }

    public boolean buscarComida(String dato) {
        boolean encontrado = false;

        if (!estaVacia()) {
            for (int i = (tope - 1); i >= 0; i--) {
                if (pilaComidas[i].equalsIgnoreCase(dato)) {
                    encontrado = true;
                    System.out.println("Comida encontrada");
                }

            }
        } else {
            System.out.println("No se ha encontrado el dato buscado");
        }
        return encontrado;
    }

    public void mostrarComidas() {
        if (!estaVacia()) {
            for (int i = (tope - 1); i >= 0; i--) {
                System.out.println("[ " + pilaComidas[i] + " ]");
            }
        } else {

            System.out.println("La pila esta vacia");

        }
    }

}
