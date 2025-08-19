
package Seno_Coseno_Tangente;

public class Operaciones {

    public static void main(String[] args) {
        
        double resultado = 0;
        double anuguloEnGrados = 45;
        double anguloEnRadianes = Math.toRadians(anuguloEnGrados);
        
        //Seno
        
        resultado = Math.sin(anguloEnRadianes);
        System.out.println("Seno de "+anuguloEnGrados+" º = "+resultado);
        
        //Coseno
        
        resultado = Math.cos(anguloEnRadianes);
        System.out.println("Coseno de "+anuguloEnGrados+" º = "+resultado);
        
        //Tangente 
        
        resultado = Math.tan(anguloEnRadianes);
        System.out.println("La tangente de "+anuguloEnGrados+" º = "+resultado);
        
        double valorIngresado = 0.707;
        
        //Arco Coseno
        anguloEnRadianes = Math.acos(valorIngresado);
        anuguloEnGrados = Math.toDegrees(anguloEnRadianes); 
        System.out.println("Arco de coseno de: " + valorIngresado + " = "+ anuguloEnGrados + " º" );
        
         //Arco Seno
        anguloEnRadianes = Math.asin(valorIngresado);
        anuguloEnGrados = Math.toDegrees(anguloEnRadianes); 
        System.out.println("Arco de seno de: " + valorIngresado + " = "+ anuguloEnGrados + " º" );
        
        //Arco Seno
        anguloEnRadianes = Math.atan(valorIngresado);
        anuguloEnGrados = Math.toDegrees(anguloEnRadianes); 
        System.out.println("Arco de Tangente de: " + valorIngresado + " = "+ anuguloEnGrados + " º" );
        
        
    }
    
    
    
}
