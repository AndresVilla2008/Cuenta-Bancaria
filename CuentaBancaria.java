import java.util.Scanner;

public class CuentaBancaria {
    private String titular;
    private String numeroCuenta;
    private double saldo;

    public CuentaBancaria(String titular, String numeroCuenta, double saldoInicial) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }

    public void mostrarDatos() {
        System.out.println("\n--- Datos de la Cuenta ---");
        System.out.println("Titular: " + titular);
        System.out.println("Número de Cuenta: " + numeroCuenta);
        System.out.println("Saldo: $" + saldo);
    }

    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Depósito exitoso de $" + cantidad);
        } else {
            System.out.println("Cantidad inválida para depositar.");
        }
    }

    public void retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
            System.out.println("Retiro exitoso de $" + cantidad);
        } else {
            System.out.println("Fondos insuficientes o cantidad inválida.");
        }
    }

    public void transferir(CuentaBancaria destino, double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
            destino.saldo += cantidad;
            System.out.println("Transferencia de $" + cantidad + " a " + destino.titular + " realizada con éxito.");
        } else {
            System.out.println("Fondos insuficientes o cantidad inválida.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre del titular de la cuenta 1: ");
        String titular1 = sc.nextLine();
        System.out.print("Ingrese el número de cuenta 1: ");
        String numero1 = sc.nextLine();
        System.out.print("Ingrese el saldo inicial de la cuenta 1: ");
        double saldo1 = sc.nextDouble();
        sc.nextLine();
        CuentaBancaria cuenta1 = new CuentaBancaria(titular1, numero1, saldo1);

        System.out.print("\nIngrese el nombre del titular de la cuenta 2: ");
        String titular2 = sc.nextLine();
        System.out.print("Ingrese el número de cuenta 2: ");
        String numero2 = sc.nextLine();
        System.out.print("Ingrese el saldo inicial de la cuenta 2: ");
        double saldo2 = sc.nextDouble();
        CuentaBancaria cuenta2 = new CuentaBancaria(titular2, numero2, saldo2);

        int opcion;
        do {
            System.out.println("\n--- Menú ---");
            System.out.println("1. Mostrar datos cuenta 1");
            System.out.println("2. Mostrar datos cuenta 2");
            System.out.println("3. Depositar en cuenta 1");
            System.out.println("4. Retirar de cuenta 1");
            System.out.println("5. Transferir de cuenta 1 a cuenta 2");
            System.out.println("0. Salir");
            System.out.print("Elija una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    cuenta1.mostrarDatos();
                    break;
                case 2:
                    cuenta2.mostrarDatos();
                    break;
                case 3:
                    System.out.print("Cantidad a depositar en cuenta 1: ");
                    double dep = sc.nextDouble();
                    cuenta1.depositar(dep);
                    break;
                case 4:
                    System.out.print("Cantidad a retirar de cuenta 1: ");
                    double ret = sc.nextDouble();
                    cuenta1.retirar(ret);
                    break;
                case 5:
                    System.out.print("Cantidad a transferir de cuenta 1 a cuenta 2: ");
                    double trans = sc.nextDouble();
                    cuenta1.transferir(cuenta2, trans);
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
