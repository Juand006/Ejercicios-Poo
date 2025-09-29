import java.util.Calendar;

class Pelicula {
    private String titulo;
    private String director;
    private int duracionMinutos;
    private int anioEstreno;
    
    // Constructor vacío
    public Pelicula() {
        this.titulo = "";
        this.director = "";
        this.duracionMinutos = 0;
        this.anioEstreno = 0;
    }
    
    // Constructor con parámetros
    public Pelicula(String titulo, String director, int duracionMinutos, int anioEstreno) {
        this.titulo = titulo;
        this.director = director;
        this.duracionMinutos = duracionMinutos;
        this.anioEstreno = anioEstreno;
    }
    
    // Getters
    public String getTitulo() {
        return titulo;
    }
    
    public String getDirector() {
        return director;
    }
    
    public int getDuracionMinutos() {
        return duracionMinutos;
    }
    
    public int getAnioEstreno() {
        return anioEstreno;
    }
    
    // Setters
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    public void setDirector(String director) {
        this.director = director;
    }
    
    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }
    
    public void setAnioEstreno(int anioEstreno) {
        this.anioEstreno = anioEstreno;
    }
    
    // Método esLarga
    public boolean esLarga() {
        return duracionMinutos > 120;
    }
    
    // Método antiguedad
    public int antiguedad() {
        int anioActual = Calendar.getInstance().get(Calendar.YEAR);
        return anioActual - anioEstreno;
    }
    
    @Override
    public String toString() {
        return "Pelicula{" +
                "titulo='" + titulo + '\'' +
                ", director='" + director + '\'' +
                ", duracionMinutos=" + duracionMinutos +
                ", anioEstreno=" + anioEstreno +
                '}';
    }
}


