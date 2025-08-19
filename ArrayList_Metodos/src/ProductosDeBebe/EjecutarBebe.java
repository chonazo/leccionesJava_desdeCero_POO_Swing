package ProductosDeBebe;

import java.util.Scanner;

public class EjecutarBebe {

    public static void main(String[] args) {
       Alimentos alimentos;
       Perfumeria perfumeria;
       
        alimentos = new Alimentos('L', 500, 1210, "leche", "sobrole", 2, 2500);
        alimentos.mostrarDatos();
        System.out.println("Precio final: " + alimentos.calcularPrecioFinal(alimentos.getPrecio()));
        alimentos.contarProducto();
        perfumeria = new Perfumeria(100, 'F', 2121, "Cremas", "Bebesito", 3, 15000);
        perfumeria.mostrarDatos();
        System.out.println("Precio final: "+perfumeria.calcularPrecioFinal(perfumeria.getPrecio()));
        perfumeria.contarProducto();
        
        System.out.println("***********");
        RegistroProductos rp = new RegistroProductos();
        rp.agregarProducto(alimentos);
        rp.agregarProducto(perfumeria);
        
        if(rp.verificarProducto(321) == false){
            
            System.out.println("No existe");
        }else{
            System.out.println("existe");
        }
        System.out.println("************************************");
        rp.listar();
    }

}
