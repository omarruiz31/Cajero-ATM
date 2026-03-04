import java.util.ArrayList;
import java.util.List;

public class Cuenta {

    private String nombre;
    private double balance;
    private int nip;
    private List<Movimiento> movimientos = new ArrayList<>();

    public Cuenta(String nombre, int nip) {
        this.nombre = nombre;
        this.nip = nip;
        movimientos.add(new Movimiento(Movimiento.Tipo.CREACION, 0));
    }

    private boolean validarNip(int intento) {
        if (intento != nip) {
            System.err.println("NIP incorrecto, intenta de nuevo.");
            return false;
        }
        return true;
    }

    public boolean deposit(double amount) {
        if (amount < 200) {
            System.out.println("El deposito minimo es de 200 $");
            return false;
        }
        this.balance += amount;
        movimientos.add(new Movimiento(Movimiento.Tipo.DEPOSITO, amount));
        return true;
    }

    public boolean withdraw(double amount, int intentoNip) {
        if (!validarNip(intentoNip)) return false;
        if (amount % 100 != 0) {
            System.out.println("Solo puedes retirar múltiplos de 100.");
            return false;
        }
        if (this.balance < amount) {
            System.out.println("Saldo insuficiente :(");
            return false;
        }
        this.balance -= amount;
        movimientos.add(new Movimiento(Movimiento.Tipo.RETIRO, amount));
        desglosarBilletes(amount);
        return true;
    }

    public boolean pagarServicio(String servicio, double monto, int intentoNip) {
        if (!validarNip(intentoNip)) return false;
        if (monto > balance) {
            System.out.println("Saldo insuficiente");
            return false;
        }
        balance -= monto;
        movimientos.add(new Movimiento(Movimiento.Tipo.PAGO, monto));
        System.out.println("Pago realizado correctamente");
        return true;
    }

    private void desglosarBilletes(double monto) {
        int[] billetes = {1000, 500, 200, 100};
        System.out.println("Se entrega:");
        for (int b : billetes) {
            int cant = (int) monto / b;
            if (cant > 0) {
                System.out.println(b + " x " + cant);
                monto %= b;
            }
        }
    }

    public void mostrarMovimientos() {
        System.out.println("---- Historial ----");
        for (Movimiento m : movimientos)
            System.out.println(m);
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public void status() {
        System.out.printf("%s, tienes %.2f $ en tu cuenta.\n", this.nombre, this.balance);
    }
}