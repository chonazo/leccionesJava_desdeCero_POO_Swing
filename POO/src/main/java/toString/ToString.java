package toString;

public class ToString {
//para usar el metodo toString definimos los atributos 

    public String nombre = "Marco";
    public int años = 16;
    public float altura = 1.80f;

    @Override
    public String toString() {
        return "ToString{" + "\nnombre=" + nombre + "\naños=" + años + "\n altura=" + altura + '}';
    }

    public static void main(String[] args) {
        ToString impresion = new ToString();
        // para imprimir los datos debemos crear una variable para poder llamar al impresion.toString para imprimir
        String datos = impresion.toString();
//usamos la variable para imprimir 
        System.out.println(datos);
    }

}
