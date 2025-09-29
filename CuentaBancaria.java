public class CuentaBancaria {
    // Atributos privados
    private String numeroCuenta;
    private String titular;
    private double saldo;

    // Constructor vacío
    public CuentaBancaria() {
        this.numeroCuenta = "";
        this.titular = "";
        this.saldo = 0.0;
    }

    // Constructor con parámetros
    public CuentaBancaria(String numeroCuenta, String titular, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldo;
    }

    // Getters y Setters
    public String getNumeroCuenta() { return numeroCuenta; }
    public void setNumeroCuenta(String numeroCuenta) { this.numeroCuenta = numeroCuenta; }

    public String getTitular() { return titular; }
    public void setTitular(String titular) { this.titular = titular; }

    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }

    // Método depositar
    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Depósito exitoso. Nuevo saldo: " + this.saldo);
        } else {
            System.out.println("El monto a depositar debe ser positivo.");
        }
    }

    // Método retirar
    public void retirar(double monto) {
        if (monto > 0) {
            if (monto <= this.saldo) {
                this.saldo -= monto;
                System.out.println("Retiro exitoso. Nuevo saldo: " + this.saldo);
            } else {
                System.out.println("Error: Fondos insuficientes.");
            }
        } else {
            System.out.println("El monto a retirar debe ser positivo.");
        }
    }

    // Método toString
    @Override
    public String toString() {
        return "Número de cuenta: " + numeroCuenta +
               "\nTitular: " + titular +
               "\nSaldo: " + saldo;
    }

    // MAIN
    public static void main(String[] args) {
        // Crear cuenta bancaria
        CuentaBancaria cuenta1 = new CuentaBancaria("123456789", "Carlos López", 1000.0);

        // Mostrar información inicial
        System.out.println(cuenta1.toString());

        // Depositar dinero
        cuenta1.depositar(500);

        // Retirar dinero
        cuenta1.retirar(300);

        // Intentar retirar más de lo que hay
        cuenta1.retirar(2000);
    }
}
