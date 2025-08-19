package Producto_ClaseStack;

public class Producto {

    private String nombre;
    private int codigo, stock;

    public Producto(String nom, int cod, int s) {
        nombre = nom;
        codigo = cod;
        stock = s;
        
    }

    public int getStock() {
        return stock;
    }

    @Override
    public String toString() {
        return "\nnombre: " + nombre + "\ncodigo: " + codigo + "\nstock: " + stock;
    }
    
    
    

}
