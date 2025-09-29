public class Museo {
    // Atributos privados
    private String nombre;
    private String ciudad;
    private int anioInauguracion;
    private int capacidadVisitantes;
    private double costoEntrada;
    private int colecciones;
    private int visitantesAnuales;

    // Constructor
    public Museo(String nombre, String ciudad, int anioInauguracion, int capacidadVisitantes,
                 double costoEntrada, int colecciones, int visitantesAnuales) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.anioInauguracion = anioInauguracion;
        this.capacidadVisitantes = capacidadVisitantes;
        this.costoEntrada = costoEntrada;
        this.colecciones = colecciones;
        this.visitantesAnuales = visitantesAnuales;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public int getAnioInauguracion() { return anioInauguracion; }
    public void setAnioInauguracion(int anioInauguracion) { this.anioInauguracion = anioInauguracion; }

    public int getCapacidadVisitantes() { return capacidadVisitantes; }
    public void setCapacidadVisitantes(int capacidadVisitantes) { this.capacidadVisitantes = capacidadVisitantes; }

    public double getCostoEntrada() { return costoEntrada; }
    public void setCostoEntrada(double costoEntrada) { this.costoEntrada = costoEntrada; }

    public int getColecciones() { return colecciones; }
    public void setColecciones(int colecciones) { this.colecciones = colecciones; }

    public int getVisitantesAnuales() { return visitantesAnuales; }
    public void setVisitantesAnuales(int visitantesAnuales) { this.visitantesAnuales = visitantesAnuales; }

    // Método antigüedad
    public int antiguedad() {
        int anioActual = java.time.Year.now().getValue();
        return anioActual - this.anioInauguracion;
    }

    // Método ingresosAnuales
    public double ingresosAnuales() {
        return this.visitantesAnuales * this.costoEntrada;
    }

    // Método promedio visitantes por colección
    public double promedioVisitantesPorColeccion() {
        if (this.colecciones == 0) return 0;
        return (double) this.visitantesAnuales / this.colecciones;
    }

    // toString sobrescrito
    @Override
    public String toString() {
        return "Museo: " + nombre +
               "\nCiudad: " + ciudad +
               "\nAño de Inauguración: " + anioInauguracion +
               "\nCapacidad de Visitantes: " + capacidadVisitantes +
               "\nCosto de Entrada: " + costoEntrada +
               "\nColecciones Permanentes: " + colecciones +
               "\nVisitantes Anuales: " + visitantesAnuales;
    }

    // MAIN
    public static void main(String[] args) {
        Museo museoPrado = new Museo("Museo del Prado", "Madrid", 1819,
                5000, 120000, 12, 2000000);

        // Mostrar información
        System.out.println(museoPrado.toString());
        System.out.println("\nAntigüedad en años: " + museoPrado.antiguedad());
        System.out.println("Ingresos anuales: " + museoPrado.ingresosAnuales());
        System.out.println("Promedio visitantes por colección: " + museoPrado.promedioVisitantesPorColeccion());
    }
}
