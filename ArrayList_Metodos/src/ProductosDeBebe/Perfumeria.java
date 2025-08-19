package ProductosDeBebe;

public class Perfumeria extends Productos {

    private int ml;
    private char aroma;

    public Perfumeria(int ml, char aroma, int codigo, String nombre, String descripcion, int cantidad, int precio) {
        super(codigo, nombre, descripcion, cantidad, precio);
        this.ml = ml;
        this.aroma = aroma;
    }

    public Perfumeria() {
    }

    public int getMl() {
        return ml;
    }

    public void setMl(int ml) {
        this.ml = ml;
    }

    public char getAroma() {
        return aroma;
    }

    public void setAroma(char aroma) {
        if (aroma == 'V' || aroma == 'F' || aroma == 'L') {
            this.aroma = aroma;
        } else {
            System.out.println("El tipo de ser [V] vainilla [F] frutilla [L] limon");
        }

    }

    public void mostrarDatos() {
        System.out.println(super.toString()+" Perfumeria " + " ml: " + ml + " aroma: " +aroma);
    }

    
    @Override
    public int contarProducto() {
      int can = 0;
      if(getNombre().equalsIgnoreCase("crenas")){
          
          System.out.println("Cantidad de cremas: "+getCantidad());
      }
      return can;
    }

    @Override
    public int calcularPrecioFinal(int precio) {
        int descuento = 0;

        descuento = (int) (precio - (precio * Calculable.descuento));
        return descuento;
    }

}
