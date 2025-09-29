public class Coche {
    // Atributos privados
    private String marca;
    private String modelo;
    private int añoFabricacion;
    private int velocidadMaxima;

    // Constructor vacío
    public Coche() {
        this.marca = "";
        this.modelo = "";   
        this.añoFabricacion = 0;
        this.velocidadMaxima = 0;
    }

    // Constructor con parámetros
    public Coche(String marca, String modelo, int añoFabricacion, int velocidadMaxima) {
        this.marca = marca;
        this.modelo = modelo;
        this.añoFabricacion = añoFabricacion;
        this.velocidadMaxima = velocidadMaxima;
    }

    // Getters y Setters
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getAñoFabricacion() { return añoFabricacion; }
    public void setAñoFabricacion(int añoFabricacion) { this.añoFabricacion = añoFabricacion; }

    public int getVelocidadMaxima() { return velocidadMaxima; }
    public void setVelocidadMaxima(int velocidadMaxima) { this.velocidadMaxima = velocidadMaxima; }

    // Método edad del coche
    public int edadCoche() {
        int añoActual = java.time.Year.now().getValue();
        return añoActual - this.añoFabricacion;
    }

    // Método esRapido
    public boolean esRapido() {
        return this.velocidadMaxima > 200;
    }

    // Método toString
    @Override
    public String toString() {
        return "Marca: " + marca +
               "\nModelo: " + modelo +
               "\nAño de Fabricación: " + añoFabricacion +
               "\nVelocidad Máxima: " + velocidadMaxima + " km/h";
    }

    // MAIN
    public static void main(String[] args) {
        // Coche con constructor vacío y luego setters
        Coche coche1 = new Coche();
        coche1.setMarca("Toyota");
        coche1.setModelo("Corolla");
        coche1.setAñoFabricacion(2015);
        coche1.setVelocidadMaxima(180);

        // Coche con constructor con parámetros
        Coche coche2 = new Coche("Ferrari", "488 Spider", 2020, 330);

        // Mostrar información
        System.out.println(coche1.toString());
        System.out.println("Edad del coche: " + coche1.edadCoche() + " años");
        System.out.println("¿Es rápido? " + coche1.esRapido());

        System.out.println("\n" + coche2.toString());
        System.out.println("Edad del coche: " + coche2.edadCoche() + " años");
        System.out.println("¿Es rápido? " + coche2.esRapido());
    }
}
