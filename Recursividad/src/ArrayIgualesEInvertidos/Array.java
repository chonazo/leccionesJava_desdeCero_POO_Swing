package ArrayIgualesEInvertidos;

public class Array {

    public boolean arraysIguales(int a1[], int a2[], int indice){
        if (indice == a1.length) {
            return true;
        } else if (a1[indice] != a2[indice]) {
            return false;
        } else {
            return arraysIguales(a1, a2, indice + 1);
        }
    }
    
    public void invertirArray(int a1[], int inicio, int fin){
        int aux;
        if(inicio < fin){
            aux = a1[inicio];
            a1[inicio] = a1[fin];
            a1[fin] = aux;
            
            invertirArray(a1, inicio +1, fin-1);
        }
    }
}
