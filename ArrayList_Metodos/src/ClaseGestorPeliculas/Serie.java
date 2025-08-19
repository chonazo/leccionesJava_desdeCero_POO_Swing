package ClaseGestorPeliculas;

public class Serie implements Entregable {

    public final static int MAYOR = 1;
    public final static int MENOR = -1;
    public final static int IGUAL = 0;

    private String titulo;
    private int numeroDeTemporadas;
    private boolean esEntregado;
    private String genero;
    private String creador;

    public Serie(String titulo, int numeroDeTemporadas, String genero, String creador) {
        this.titulo = titulo;
        this.numeroDeTemporadas = numeroDeTemporadas;
        this.esEntregado = false;
        this.genero = genero;
        this.creador = creador;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getNumeroDeTemporadas() {
        return numeroDeTemporadas;
    }

    public void setNumeroDeTemporadas(int numeroDeTemporadas) {
        this.numeroDeTemporadas = numeroDeTemporadas;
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

    public String getCreador() {
        return creador;
    }

    public void setCreador(String creador) {
        this.creador = creador;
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
        Serie serie = (Serie) objeto;
        if (numeroDeTemporadas > serie.getNumeroDeTemporadas()) {
            estado = MAYOR;
        } else if (numeroDeTemporadas == serie.numeroDeTemporadas) {
            estado = IGUAL;
        }

        return estado;

    }
    
    public boolean equals(Serie serie) {
        if (titulo.equalsIgnoreCase(serie.getTitulo()) && creador.equalsIgnoreCase(serie.getCreador())) {
            return true;
        }
        return false;
    }
    

    @Override
    public String toString() {
        return "\ntitulo: " + titulo
                + "\nnumeroDeTemporadas: " + numeroDeTemporadas
                + "\nesEntregado: " + esEntregado
                + "\ngenero: " + genero
                + "\ncreador: " + creador;
    }

}
