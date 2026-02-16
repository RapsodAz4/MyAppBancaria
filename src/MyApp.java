import java.util.Scanner;

public class MyApp {
    public static void main(String[] args) {
        String nombre = "Mario";
        String tipoDeCuenta = "Ahorros";
        double saldo = 1500.75;
        int opcion = 0;

        System.out.println("********************");
        System.out.println("\nBienvenido a tu cuenta bancaria " + nombre);
        System.out.println("Tipo de cuenta: " + tipoDeCuenta);
        System.out.println("Su saldo actual es: $" + saldo );
        System.out.println("\n********************");

        String menu = """
                ***ESCRIBA LO QUE QUIERE HACER***
                1. Consultar saldo
                2. Retira dinero
                3. Depositar dinero
                4. Salir
                """;
        Scanner teclado = new Scanner(System.in);
        while (opcion != 4) {
            System.out.println(menu);
            System.out.print("Ingrese su opción: ");
            opcion = teclado.nextInt();

            switch (opcion){
                case 1:
                    System.out.println("Su saldo actual es: $"+ saldo);
                    break;
                case 2:
                    System.out.println("¿Cuánto dinero desea retirar?");
                    double montoRetiro = teclado.nextDouble();
                    if (montoRetiro > saldo){
                        System.out.println("Saldo insuficiente");
                    }else {
                        saldo = saldo - montoRetiro;
                        System.out.println("Retiro exitoso. Su nuevo saldo es: $ " + saldo);
                    }
                    break;
                case 3:
                    System.out.println("¿Cuánto dinero desea depositar?");
                    double valorDeposito = teclado.nextDouble();
                    saldo += valorDeposito;
                    System.out.println("Depósito exitoso. Su nuevo saldo es: $ " + saldo);
                    break;
                case 4:
                    System.out.println("Gracias por usar nuestros servicios. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida. Por favor, intente de nuevo.");
            }
        }
    }
}
