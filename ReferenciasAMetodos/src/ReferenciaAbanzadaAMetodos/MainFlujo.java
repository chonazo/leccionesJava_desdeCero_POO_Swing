package ReferenciaAbanzadaAMetodos;


import java.util.List;
import java.util.Random;

public class MainFlujo {

    public static void main(String[] args) {
        MainFlujo main = new MainFlujo();
    }
        Random Random = new Random();
        private int randomInt(){
            return Random.nextInt(10);
        }
        
        
    public MainFlujo() {
                      
        Integer total = Flujo.proveer(10, this::randomInt)
                .filtrar(NumberUtil::esPrimo) 
                //.ordenar((valor1,valor2)-> valor1-valor2)
                //.ordenar(Integer::compare)
                //.ordenar((valor1,valor2)-> valor1.compareTo(valor2))
                .ordenar(Integer::compareTo)
                .transformar(NumberUtil::elevarAlCuadrado)
                //.transformar(valor -> new Descripcion(valor))
                .transformar(Descripcion::new)
                .actuar(System.out::println)
                //.transformar(descripcion -> descripcion.getValue())
                .transformar(Descripcion::getValue)
                .reducir(0, Integer::sum);
        System.out.println("Reduccion: " + total);
    }

}
