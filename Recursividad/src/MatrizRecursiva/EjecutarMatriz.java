package MatrizRecursiva;

public class EjecutarMatriz {
    
    public static void main(String[] args) {
        Matriz matriz = new Matriz();
        
        int[][] m = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        
        matriz.recorrerMatrizRecursivo(m, 0, 0);
    }
    
}
