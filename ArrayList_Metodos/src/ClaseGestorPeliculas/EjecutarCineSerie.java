package ClaseGestorPeliculas;

import java.util.ArrayList;
import java.util.List;

public class EjecutarCineSerie {

    public static void main(String[] args) {
        List<Serie> listaSerie = new ArrayList<>();
        List<VideoJuego> listaVideoJuegos = new ArrayList<>();

        listaSerie.add(new Serie("El juego del calamar", 1, "accion", "Hwang Dong-hyuk"));
        listaSerie.add(new Serie("Juegos de tronos", 8, "fantasía medieval", "David Benioff"));
        listaSerie.add(new Serie("Los Simpsons", 25, "comedia", "Matt Groening"));

        listaVideoJuegos.add(new VideoJuego("Super Mario Bros", 5, "campaña", "Nintendo"));
        listaVideoJuegos.add(new VideoJuego("Call of duty", 10, "Belico", "Treyarch"));
        listaVideoJuegos.add(new VideoJuego("Age of Empires", 4, "Belico", " Microsoft"));

        //entregamos los elementos de las listas de serie
        for (int i = 0; i < listaSerie.size(); i++) {
            listaSerie.get(i).entregar();
        }
        //entregamos los elementos de las listas de Videos juegos
        for (int j = 0; j < listaVideoJuegos.size(); j++) {
            listaVideoJuegos.get(j).entregar();
        }

        //esta variable nos sirve para contar el nº de articulos entregados 
        int entregados = 0;
        //devolvemos los elementos de la lista de serie
        for (int i = 0; i < listaSerie.size(); i++) {
            if (listaSerie.get(i).comprobarSiElArticuloEsEntregado()) {
                entregados++;
                listaSerie.get(i).devolver();
            }
        }

        for (int i = 0; i < listaVideoJuegos.size(); i++) {
            if (listaVideoJuegos.get(i).comprobarSiElArticuloEsEntregado()) {
                entregados++;
                listaVideoJuegos.get(i).devolver();
            }
        }

        System.out.println("Hay " + entregados + " Articulos entregados");
        System.out.println("");

        Serie serieMayor = listaSerie.get(0);
        VideoJuego videoJuegoMayor = listaVideoJuegos.get(0);
        //Hallamos el mayor elemento de la lista de serie 
        for (int i = 0; i < listaSerie.size(); i++) {
            if (listaSerie.get(i).compareTo(serieMayor) == Serie.MAYOR) {
                serieMayor = listaSerie.get(i);
            }
        }
        //Hallamos el mayor elemento de la lista de videos juegos 
        for (int i = 0; i < listaVideoJuegos.size(); i++) {
            if (listaVideoJuegos.get(i).compareTo(videoJuegoMayor) == Serie.MAYOR) {
                videoJuegoMayor = listaVideoJuegos.get(i);
            }
        }

        Serie serieMenor = listaSerie.get(0);
        VideoJuego videoJuegoMenor = listaVideoJuegos.get(0);

        //Hallamos el menor elemento de la lista de serie 
        for (int i = 0; i < listaSerie.size(); i++) {
            if (listaSerie.get(i).compareTo(serieMenor) == Serie.MENOR) {
                serieMenor = listaSerie.get(i);
            }
        }
        //Hallamos el menor elemento de la lista de videos juegos 
        for (int i = 0; i < listaVideoJuegos.size(); i++) {
            if (listaVideoJuegos.get(i).compareTo(videoJuegoMenor) == Serie.MENOR) {
                videoJuegoMenor = listaVideoJuegos.get(i);
            }
        }
        System.out.println("Articulos mayores: ");
        System.out.println("-------------------");

        System.out.println(serieMayor);
        System.out.println("");
        System.out.println(videoJuegoMayor);

        System.out.println("");
        System.out.println("");

        System.out.println("Articulos menores: ");
        System.out.println("-------------------");

        System.out.println(serieMenor);
        System.out.println("");
        System.out.println(serieMenor);

    }

}
