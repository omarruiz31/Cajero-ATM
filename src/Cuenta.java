import java.util.Scanner;

public class Cuenta {

    private String nombre;
    private double balance;

    public Cuenta(String nombre) {
        this.nombre = nombre;
    }

    public boolean deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            return true;
        } else {
            System.out.println("El valor a depositar tiene que ser mayor que 0.");
            return false;
        }
    }

    public boolean withdraw(double amount) {
        if (this.balance < amount) {
            System.out.println("Saldo insuficicente :(");
            return false;
        } else {
            this.balance -= amount;
            return true;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void status() {
        System.out.printf("%s, tienes %.2f $ en tu cuenta.\n", this.nombre, this.balance);
    }

}