
package controldeelectrodomiestico;


public class Televisor extends Electrodomestico{
    private int resolucion;
    private boolean sincronicadorTDT;

    @Override
    public double obtenerPrecioFinal() {
       double plus = super.obtenerPrecioFinal();
       if(resolucion > 40){
       plus += precioBase * 0.3;
       }
       if (sincronicadorTDT){
       plus+=50;
       }
       return plus;
    }
    
    
    
    
    
    public Televisor(String color, char consumoEnergetico, double precioBase, double peso,int resolucion,boolean sincronicadorTDT) {
        super(color, consumoEnergetico, precioBase, peso);
        this.resolucion = resolucion;
        this.sincronicadorTDT = sincronicadorTDT;
    }
    
}
