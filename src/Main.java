import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Nombre:");
        String name = sc.next();

        System.out.println("Crea tu NIP:");
        int nip = sc.nextInt();

        Cuenta c1 = new Cuenta(name, nip);

        int opcion = 0;

        do {

            System.out.println("\n1. Consultar saldo");
            System.out.println("2. Depositar");
            System.out.println("3. Retirar");
            System.out.println("4. Pagar servicio");
            System.out.println("5. Ver movimientos");
            System.out.println("6. Salir");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1 -> c1.status();

                case 2 -> {
                    System.out.println("Cantidad:");
                    double value = sc.nextDouble();
                    c1.deposit(value);
                }

                case 3 -> {
                    System.out.println("Cantidad:");
                    double value = sc.nextDouble();

                    System.out.println("NIP:");
                    int intento = sc.nextInt();

                    c1.withdraw(value, intento);
                }

                case 4 -> {
                    System.out.println("Servicio:");
                    String servicio = sc.next();

                    System.out.println("Monto:");
                    double monto = sc.nextDouble();

                    System.out.println("NIP:");
                    int intento = sc.nextInt();

                    c1.pagarServicio(servicio, monto, intento);
                }

                case 5 -> c1.mostrarMovimientos();

        }

        } while (opcion != 6);

        sc.close();
    }
}