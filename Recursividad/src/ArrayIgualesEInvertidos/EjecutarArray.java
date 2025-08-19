
package ArrayIgualesEInvertidos;

public class EjecutarArray {

    public static void main(String[] args) {
       int[] a1 = {1,2,3,4,5,6};
       int[] a2 = {1,2,3,4,5};
       Array array = new Array();
       
       if(a1.length == a2.length){
           System.out.println(array.arraysIguales(a1, a2, 0));
       }else{
           System.out.println(false);
       }
       
       array.invertirArray(a1, 0, a1.length -1);
       
        for (int i = 0; i < a1.length; i++) {
            System.out.print("[ " +a1[i] + " ]");
        }
    }
    
}
