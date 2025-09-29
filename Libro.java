public class Libro {
    // Atributos privados
    private String titulo;
    private String autor;
    private int numeroPaginas;
    private int anioPublicacion;

    // Constructor por defecto
    public Libro() {
        this.titulo = "";
        this.autor = "";
        this.numeroPaginas = 0;
        this.anioPublicacion = 0;
    }

    // Constructor con parámetros
    public Libro(String titulo, String autor, int numeroPaginas, int anioPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
        this.anioPublicacion = anioPublicacion;
    }

    // Getters y Setters
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public int getNumeroPaginas() { return numeroPaginas; }
    public void setNumeroPaginas(int numeroPaginas) { this.numeroPaginas = numeroPaginas; }

    public int getAnioPublicacion() { return anioPublicacion; }
    public void setAnioPublicacion(int anioPublicacion) { this.anioPublicacion = anioPublicacion; }

    // Método esAntiguo
    public boolean esAntiguo() {
        int anioActual = java.time.Year.now().getValue();
        return (anioActual - this.anioPublicacion) > 20;
    }

    // Método toString
    @Override
    public String toString() {
        return "Título: " + titulo +
               "\nAutor: " + autor +
               "\nNúmero de páginas: " + numeroPaginas +
               "\nAño de publicación: " + anioPublicacion;
    }

    // MAIN
    public static void main(String[] args) {
        // Libro con constructor por defecto
        Libro libro1 = new Libro("Cien Años de Soledad", "Gabriel García Márquez", 471, 1967);

        // Libro con constructor por parámetros
        Libro libro2 = new Libro("El psicoanalista", "John Katzenbach", 512, 2002);

        // Mostrar información
        System.out.println(libro1.toString());
        System.out.println("¿Es antiguo? " + libro1.esAntiguo());

        System.out.println("\n" + libro2.toString());
        System.out.println("¿Es antiguo? " + libro2.esAntiguo());
    }
}
