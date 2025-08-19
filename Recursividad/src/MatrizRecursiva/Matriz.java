package MatrizRecursiva;

public class Matriz {

    public void recorrerMatrizRecursivo(int m[][], int i, int j) {
        System.out.print("[ " +m[i][j] + " ]");
        
        if (i != m.length - 1 || j != m[i].length - 1) {
            if (j == m[i].length - 1) {
                i++;
                j = 0;
                System.out.println("");
            } else {
                j++;
            }
            recorrerMatrizRecursivo(m, i, j);
        }
    }
}
