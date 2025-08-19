
package ContarLetras;

public class EjecutarCadena {

    public static void main(String[] args) {
       String cadena = "Hello Putos";
       int indice = 0;
       
       Cadena cadena1 = new Cadena();
        System.out.println("Hay " + cadena1.cuentaCaracteres(cadena, indice) + " caracteres");
        
        cadena1.mostrarCadena(cadena, indice);
        System.out.println("");
       
    }
}
