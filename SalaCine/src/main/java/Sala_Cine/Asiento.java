package Sala_Cine;

public class Asiento {

    private char letra;
    private int fila;
    private Espectador espectador;

    public Asiento(char letra, int fila) {
        this.letra = letra;
        this.fila = fila;
        this.espectador = null;
    }

    public char getLetra() {
        return letra;
    }

    public void setLetra(char letra) {
        this.letra = letra;
    }

    public int getFila() {
        return fila;
    }

    public void setFila(int fila) {
        this.fila = fila;
    }

    public int edadEspectador() {
        return espectador.getEdad();
    }

    public void setEspectador(Espectador espectador) {
        this.espectador = espectador;
    }

    public boolean ocupado() {
        return espectador != null;

    }

}
