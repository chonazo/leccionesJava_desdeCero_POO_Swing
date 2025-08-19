
package ProductosDeBebe;

import java.util.ArrayList;

public class RegistroProductos {
    ArrayList <Productos> productos;

    public RegistroProductos() {
        productos = new ArrayList<Productos>() ;
    }
    
    public void agregarProducto(Productos nuevoProductos){
        if (this.verificarProducto(nuevoProductos.getCodigo()) == false){
        productos.add(nuevoProductos);
    }else{
            System.out.println("EL producto existe");
            }
    }
    
    public void listar(){
        for(Productos temporalProducto : productos){
            System.out.println(temporalProducto.toString());
        }
    }
    
    public boolean verificarProducto(int codigo){
        boolean existe = false;
        for(Productos temporalProductos : productos){
            if(temporalProductos.getCodigo() == codigo){
                existe = true;
                break;
            }
        }
        return existe;
    }
    
    public void eliminarProducto(String nombre){
        for (int i = 0; i < productos.size(); i++) {
            if(productos.get(i).getNombre().equalsIgnoreCase(nombre)){
                productos.remove(i);
                i--;
            }
        }
        
    }
    
}
