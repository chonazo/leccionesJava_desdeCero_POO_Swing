package tablero;

public class Tablero {

    private int x;
    private int y;

    public Tablero(int x, int y) {
        this.x = x;
        this.y = y;
    }

    //en la posicion (y) positivo
    public void moverArriba(int incremento) {
        y += incremento;
    }

    //en la posicion (y) negativo
    public void moverAbajo(int decremento) {
        y -= decremento;
    }

    //en la posicion (x) positivo
    public void moverDerecha(int incremento) {
        x += incremento;
    }

    //el la posicion (x) negativo
    public void moverIzquierda(int decremento) {
        x -= decremento;

    }
    //los metodos get de (x) e (y) retornaran el valor cde los atributos de la clase Tablero
    //cuando se les requiera en el metodo main  
    //retorna los valores de (x)
    public int getX() {
        return x;
    }
    
    //retorna los valores de (y)
    public int getY() {
        return y;
    }

    
    public void Menu(){
        System.out.println("***** Opciones del Menu *****");
        System.out.println("1. Mover hacia arriba");
        System.out.println("2. Mover hacia la derecha");
        System.out.println("3. Mover hacia abajo");
        System.out.println("4. Mover hacia la izquierda");
        System.out.println("5. Salir");
        System.out.print("Digite la opcion que quiera: ");
    }
   
}
