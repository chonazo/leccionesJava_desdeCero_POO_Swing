package ProductosDeBebe;

/**
 *
 * @author User
 */
public class Alimentos extends Productos {

    private char tipo;
    private int pesogramos;

    public Alimentos(char tipo, int pesogramos, int codigo, String nombre, String descripcion, int cantidad, int precio) {
        super(codigo, nombre, descripcion, cantidad, precio);
        this.tipo = tipo;
        this.pesogramos = pesogramos;
    }

    public Alimentos() {
    }

    public char getTipo() {
        return tipo;
    }

    public void setTipo(char tipo) {
        if (tipo == 'L' || tipo == 'Y') {
            this.tipo = tipo;
        } else {
            System.out.println("El tipo debe ser [L] Leche o [Y] Yogurt");
        }

    }

    public int getPesogramos() {
        return pesogramos;
    }

    public void setPesogramos(int pesogramos) {
        this.pesogramos = pesogramos;
    }

    public int contarProducto() {
        int can = 0;
        if (tipo == 'L') {
            System.out.println("Cantidad de leche: " + getCantidad());
        }
        return can;
    }

    @Override
    public int calcularPrecioFinal(int precio) {
        int descuento = 0;

        descuento = (int) (precio - (precio * Calculable.descuento));
        return descuento;

    }
    
    public void mostrarDatos(){
        System.out.println(super.toString() + " Alimentos " + " Tipo " + tipo + " pesogramos " +pesogramos);
    }
}
