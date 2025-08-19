package cajeroautomatico;

public class ValidacionNumero {
//esta convercion se realiza solo porque el entorno grafico es String y debemos ingresar un valor int (entero)
    public static boolean isNum(String cadena) {
        try {
            //se valida la cadena(String) a int y nos retorna true
            int numero = Integer.parseInt(cadena);
            return true;

        }   // si no logra validar nos imprimira error y nos retornara false
            catch (NumberFormatException error) {
            System.out.println("error");
            return false;
           
        }

    }
}
