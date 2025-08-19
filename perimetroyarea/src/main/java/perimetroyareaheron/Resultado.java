package perimetroyareaheron;

import java.util.Scanner;

public class Resultado {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Perimetro perimetro = new Perimetro();
        Area area = new Area();
        Menu menu = new Menu();
        Heron heron = new Heron();
        int opcion;

        do {
            menu.MostrarMenuBienvenida();
            System.out.print("Digite la opcion que quiera: ");
            opcion = teclado.nextInt();
            System.out.println("");

            switch (opcion) {
                case 1:
                    menu.MostrarMenuPerimetro();
                    System.out.print("Digite la opcion que quiera: ");
                    int opcionPerimetro = teclado.nextInt();

                    switch (opcionPerimetro) {
                        case 1:
                            float lado = 0;

                            System.out.println("PERIMETRO DE UN CUADRADO");

                            System.out.print("Ingrese el lado del cuadrado: ");
                            lado = teclado.nextFloat();

                            float percuadrado = perimetro.CalcularPerimetroCuadrado(lado);

                            System.out.println("El perimetro del cuadrado es: " + percuadrado);
                            System.out.println("");

                            break;

                        case 2:
                            float diametro = 0;
                            System.out.println("PERIMETRO DE UN CIRCULO");

                            System.out.print("Ingrese el diametro del circulo: ");
                            diametro = teclado.nextFloat();

                            float perCir = perimetro.CalcularPerimetroCirculo(diametro);

                            System.out.println("El perimetro del circulo es: " + perCir);
                            System.out.println("");

                            break;

                        case 3:

                            float lado1 = 0,
                             lado2 = 0,
                             lado3 = 0;

                            System.out.println("PERIMETRO DE UN TRIANGULO");

                            System.out.print("Ingrese el primer lado del triangulo: ");
                            lado1 = teclado.nextFloat();

                            System.out.print("Ingrese el segundo lado del triangulo: ");
                            lado2 = teclado.nextFloat();

                            System.out.print("Ingrese el tercer lado del triangulo: ");
                            lado3 = teclado.nextFloat();

                            float perTri = perimetro.CalcularPerimetroTriangulo(lado1, lado2, lado3);

                            System.out.println("El perimetro del trinagulo es: " + perTri);
                            System.out.println("");

                            break;

                        case 4:

                            float base = 0,
                             altura = 0;
                            System.out.println("PERIMETRO DE UN RECTANGULO");

                            System.out.print("Ingrese la base del rectangulo: ");
                            base = teclado.nextFloat();

                            System.out.print("Ingrese la altura del rectangulo: ");
                            altura = teclado.nextFloat();

                            perimetro.CalcularPerimetroRectangulo(base, altura);
                            System.out.println("El perimetro del rectangulo es: ");
                            System.out.println("");
                            break;

                        default:

                            System.out.println("OPCION NO VALIDA VUELVA A INTENTAR");
                            System.out.println("");

                            break;

                    }
                    break;

                case 2:
                    menu.MostrarMenuArea();
                    System.out.print("Digite la opcion que quiera: ");
                    int eleccionArea = teclado.nextInt();

                    switch (eleccionArea) {

                        case 1:

                            float lado;
                            System.out.println("AREA DE UN CUADRADO");

                            System.out.print("Digite el lado del cuadrado: ");
                            lado = teclado.nextFloat();

                            float ArCuad = area.CalcularAreaCuadrado(lado);

                            System.out.println("El area del cuadrado es: " + ArCuad);
                            System.out.println("");

                            break;

                        case 2:

                            float radio;
                            System.out.println("AREA DE UN CIRCULO");

                            System.out.print("Digite el radio del circulo: ");
                            radio = teclado.nextFloat();

                            float ArCir = area.CalcularAreaCirculo(radio);

                            System.out.println("El area de un circulo es: " + ArCir);
                            System.out.println("");

                            break;

                        case 3:
                            float base,
                             altura;
                            System.out.println("AREA DE UN TRIANGULO");

                            System.out.print("Digite la base del trinagulo: ");
                            base = teclado.nextFloat();

                            System.out.print("Digite la altura del trinagulo: ");
                            altura = teclado.nextFloat();

                            float ArTri = area.CalcularAreaTriangulo(base, altura);

                            System.out.println("El area de un trinagulo es: " + ArTri);
                            System.out.println("");

                            break;

                        case 4:
                            float alturaR,
                             baseR;
                            System.out.println("AREA DE UN RECTANGULO");

                            System.out.print("Digite la base del rectangulo: ");
                            baseR = teclado.nextFloat();

                            System.out.print("Digite la altura del rectangulo: ");
                            alturaR = teclado.nextFloat();

                            float ArRe = area.CalcularAreaRectangulo(alturaR, baseR);

                            System.out.println("El area de un rectangulo es: " + ArRe);
                            System.out.println("");

                            break;

                        default:

                            System.out.println("OPCION NO VALIDA VUELVA A INTENTAR");
                            System.out.println("");

                            break;

                    }

                    break;

                case 3:
                    
                    System.out.println("CALCULO LEY DE HERON");
                    
                    float a,
                     b,
                     c;

                    System.out.print("Ingrese el lado a: ");
                    a = teclado.nextFloat();

                    System.out.print("Ingrese el lado b: ");
                    b = teclado.nextFloat();

                    System.out.print("Ingrese el lado c: ");
                    c = teclado.nextFloat();

                    float LeHe = heron.calcularLeyHeron(a, b, c);

                    System.out.println("El resultado de la ley de Heron es: " + LeHe);
                    System.out.println("");

                    break;

                case 4:
                    opcion = 4;
                    System.out.println("");
                    System.out.println("GRACIAS HASTA PRONTO");
                    
                    break;

                default:
                    System.out.println("");
                    System.out.println("***LA OPCION DIGITADA NO EXISTE, VUELVA A INTENTAR***");
                    break;

            }

        } while (opcion != 4);

    }

}
