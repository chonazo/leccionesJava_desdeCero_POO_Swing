package ClasePeliculasFuncional;

public class Peliculas {

    private String titulos;
    private String director;
    private int estreno;

    public Peliculas(String titulos, String director, int estreno) {
        this.titulos = titulos;
        this.director = director;
        this.estreno = estreno;
    }

    public String getTitulos() {
        return titulos;
    }

    public void setTitulos(String titulos) {
        this.titulos = titulos;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getEstreno() {
        return estreno;
    }

    public void setEstreno(int estreno) {
        this.estreno = estreno;
    }

    @Override
    public String toString() {
        return "Peliculas{" + "titulos: " + titulos + ", director: " + director + ", estreno: " + estreno;
    }
    
}
