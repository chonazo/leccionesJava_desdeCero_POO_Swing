package ControlDeMusica;

import java.util.ArrayList;

public class Albun {

    private ArrayList<Cancion> listaCanciones = new ArrayList<>();

    public Albun() {
    }

    public ArrayList<Cancion> getListaCanciones() {
        return listaCanciones;
    }

    public void setListaCanciones(ArrayList<Cancion> listaCanciones) {
        this.listaCanciones = listaCanciones;
    }

    public void agregarCancion(Cancion cancion) {
        boolean existe = false;
        for (Cancion tempCancion : listaCanciones) {
            if (tempCancion.getNombre().equals(cancion.getNombre())
                    && tempCancion.getInterprete().getNombre().equals(cancion.getInterprete().getNombre())) {
                existe = true;
            }
        }
        listaCanciones.add(cancion);
    }

    public void listarCanciones() {
        for (Cancion lista : listaCanciones) {
            System.out.println(lista.getNombre() + " " + lista.getInterprete().getNombre());
        }
    }

    public void eliminarCanciones(String nombre) {
        //  boolean existe;
        for (Cancion lista : listaCanciones) {
            if (nombre.equalsIgnoreCase(lista.getNombre())) {
                //existe = true;
                listaCanciones.remove(lista);
                break;
            }
        }
    }
}
