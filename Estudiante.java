public class Estudiante {
    // Atributos privados
    private String nombre;
    private int edad;
    private String carrera;
    private double promedio;

    // Constructor vacío
    public Estudiante() {
        this.nombre = "";
        this.edad = 0;
        this.carrera = "";
        this.promedio = 0.0;
    }

    // Constructor con parámetros
    public Estudiante(String nombre, int edad, String carrera, double promedio) {
        this.nombre = nombre;
        this.edad = edad;
        this.carrera = carrera;
        this.promedio = promedio;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }

    public double getPromedio() { return promedio; }
    public void setPromedio(double promedio) { this.promedio = promedio; }

    // Método aprobo
    public boolean aprobo() {
        return this.promedio >= 3.0;
    }

    // Método esMayorEdad
    public boolean esMayorEdad() {
        return this.edad >= 18;
    }

    // Método toString
    @Override
    public String toString() {
        return "Nombre: " + nombre +
               "\nEdad: " + edad +
               "\nCarrera: " + carrera +
               "\nPromedio: " + promedio;
    }

    // MAIN
    public static void main(String[] args) {
        // Crear estudiante
        Estudiante estudiante1 = new Estudiante("Juan Pérez", 19, "Ingeniería de Sistemas", 3.5);

        // Mostrar información
        System.out.println(estudiante1.toString());
        System.out.println("¿Aprobó? " + estudiante1.aprobo());
        System.out.println("¿Es mayor de edad? " + estudiante1.esMayorEdad());
    }
}
