import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Hola ¿Cual es tu nombre?");
        var name = sc.next();

        System.out.println("Crea tu NIP:");
        int nip = sc.nextInt();

        Cuenta c1 = new Cuenta(name,nip);
        int opcion = 0;

        do {
            System.out.printf("\nHola %s que quieres hacer?\n", c1.getNombre());
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depositar");
            System.out.println("3. Retirar");
            System.out.println("4. Pagar servicio");
            System.out.println("5. Ver movimientos");
            System.out.println("6. Salir");
            opcion = sc.nextInt();

            switch (opcion){
                case 1 -> c1.status();
                case 2 -> {
                    System.out.println("Cuanto quieres depositar ?");
                    double value = sc.nextDouble();
                    if (c1.deposit(value)) {
                        System.out.printf("Depositando %.2f $...\n", value);
                    }
                }
                case 3 -> {
                    System.out.println("Cuanto quieres retirar?");
                    double value = sc.nextDouble();

                    System.out.println("Ingresa tu NIP:");
                    int intento = sc.nextInt();

                    if (c1.withdraw(value, intento))
                        System.out.printf("Retirando %.2f $...\n", value);
                }
                case 4 -> {
                    System.out.println("Que servicio quieres pagar?");
                    String servicio = sc.next();

                    System.out.println("Monto:");
                    double monto = sc.nextDouble();

                    System.out.println("Ingresa tu NIP:");
                    int intento = sc.nextInt();

                    c1.pagarServicio(servicio, monto, intento);
                }
                case 5 -> c1.mostrarMovimientos();
                case 6 -> System.out.println("Hasta luego " + c1.getNombre());
            }

        }
        while(opcion != 6);
        sc.close();
    }
}