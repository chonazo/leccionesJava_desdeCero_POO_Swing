package ClaseGestorPeliculas;

public class VideoJuego implements Entregable {

    public final static int MAYOR = 1;
    public final static int MENOR = -1;
    public final static int IGUAL = 0;

    private String titulo;
    private int horasEstimadas;
    private boolean esEntregado;
    private String genero;
    private String compañia;

    public VideoJuego(String titulo, int horasEstimadas, String genero, String compañia) {
        this.titulo = titulo;
        this.horasEstimadas = horasEstimadas;
        this.esEntregado = false;
        this.genero = genero;
        this.compañia = compañia;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getHorasEstimadas() {
        return horasEstimadas;
    }

    public void setHorasEstimadas(int horasEstimadas) {
        this.horasEstimadas = horasEstimadas;
    }

    public boolean isEsEntregado() {
        return esEntregado;
    }

    public void setEsEntregado(boolean esEntregado) {
        this.esEntregado = esEntregado;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getCompañia() {
        return compañia;
    }

    public void setCompañia(String compañia) {
        this.compañia = compañia;
    }

    @Override
    public void entregar() {
        esEntregado = true;
    }

    @Override
    public void devolver() {
        esEntregado = false;
    }

    @Override
    public boolean comprobarSiElArticuloEsEntregado() {

        if (esEntregado) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public int compareTo(Object objeto) {
        int estado = MENOR;

        VideoJuego juego = (VideoJuego) objeto;

        if (horasEstimadas > juego.horasEstimadas) {
            estado = MAYOR;
        } else if (horasEstimadas == juego.horasEstimadas) {
            estado = IGUAL;

        }
        return estado;

    }

    public boolean equals(VideoJuego juego) {

        if (titulo.equalsIgnoreCase(juego.getTitulo()) && compañia.equalsIgnoreCase(juego.getCompañia())) {
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "\ntitulo: " + titulo
                + "\nhorasEstimadas: " + horasEstimadas
                + "\nesEntregado: " + esEntregado
                + "\ngenero: " + genero
                + "\ncompañia: " + compañia;
    }

}
