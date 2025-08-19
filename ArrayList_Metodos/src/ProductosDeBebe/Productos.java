package ProductosDeBebe;

/**
 * Esta clase hereda de la interfas Calculable
 */
public abstract class Productos implements Calculable {

    private int codigo;
    private String nombre;
    private String descripcion;
    private int cantidad;
    private int precio;

    public Productos(int codigo, String nombre, String descripcion, int cantidad, int precio) {
        this.codigo = codigo;
        this.setNombre(nombre);
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    public Productos() {
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        //definimos un entero para la variable nombre 
        int largo;
        largo = nombre.length();

        if (largo > 0) {//si largo no esta vacio 
            this.nombre = nombre;
        } else {//si esta vacio saldra este mensaje
            System.out.println("El nombre no debe quedar en blanco");
        }

        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
    //condicionamos para que precio sea mayor a cero y tenga un valor
        if (precio > 0) {
            this.precio = precio;
        } else {
            System.out.println("El precio debe ser mnayor a cero");
        }

    }

    @Override
    public String toString() {
        return "codigo: " + codigo + ", nombre: " + nombre + ", descripcion: " + descripcion + ", cantidad:" + cantidad + ", precio: " + precio;
    }

    public abstract int contarProducto();

    public int contarProducto(int cantidad, String dia) {
        int total = 0;
        int descuento = 0;
        descuento = calcularPrecioFinal(precio);
        total = this.precio * cantidad - descuento * cantidad;
        return total;
    }

}
