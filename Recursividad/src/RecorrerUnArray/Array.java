
package RecorrerUnArray;

public class Array {

    public void RecorrerArrayRecursivamente(int arreglo[], int posicion){
        //pocicionamos int posicion al inicio del arreglo en la posicion 0 del array
        if(posicion != (arreglo.length)){
            System.out.print("[ " + arreglo[posicion] + " ] ");
            RecorrerArrayRecursivamente(arreglo, posicion + 1);
        }
    }
    
}
