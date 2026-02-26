import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Hola cual es tu nombre?");
        var name = sc.next();

        Cuenta c1 = new Cuenta(name);
        int opcion = 0;

        do {
            System.out.printf("Hola %s que quieres hacer ?? \n",c1.getNombre());
            System.out.println("1. Consultar tu dinero");
            System.out.println("2. Depositar");
            System.out.println("3. Retirar");
            System.out.println("4. Salir");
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
                    System.out.println("Cuanto quieres retirar ?");
                    double value = sc.nextDouble();
                    if (c1.withdraw(value)) {
                        System.out.printf("Retirando %.2f $...\n", value);
                    }
                }
                case 4 -> {
                    System.out.println("Hasta luego. " + c1.getNombre());
                }
            }
        }
        while(opcion != 4);
        sc.close();
    }
}
