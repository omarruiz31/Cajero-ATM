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
    }

    public boolean validarNip(int intento) {
        if (intento != nip) {
            System.out.println("NIP incorrecto");
            return false;
        }
        return true;
    }

    public boolean deposit(double amount) {
        balance += amount;
        movimientos.add(new Movimiento(Movimiento.Tipo.DEPOSITO, amount));
        return true;
    }

    public boolean withdraw(double amount, int intentoNip) {

        if (!validarNip(intentoNip)) return false;

        if (amount < 200) {
            System.out.println("El retiro minimo es 200");
            return false;
        }

        if (amount % 100 != 0) {
            System.out.println("Solo puedes retirar multiplos de 100");
            return false;
        }

        if (balance < amount) {
            System.out.println("Saldo insuficiente");
            return false;
        }

        balance -= amount;
        movimientos.add(new Movimiento(Movimiento.Tipo.RETIRO, amount));
        return true;
    }

    public boolean pagarServicio(String servicio, double monto, int intentoNip) {

        if (!validarNip(intentoNip)) return false;

        if (monto > balance) {
            System.out.println("Saldo insuficiente");
            return false;
        }

        balance -= monto;

        System.out.println("Pago realizado");
        return true;
    }

    public void mostrarMovimientos() {
        System.out.println("---- Historial ----");

        for (Movimiento m : movimientos) {
            System.out.println(m);
        }
    }

    public String getNombre() { return nombre; }

    public double getBalance() { return balance; }

    public void status() {
        System.out.printf("%s, saldo: %.2f $\n", nombre, balance);
    }
}