import java.util.Scanner;

public class CuentaBancaria {
    enum TipoCuenta { AHORROS, CORRIENTE }

    String nombresTitular;
    String apellidosTitular;
    int númeroCuenta;
    TipoCuenta tipoCuenta;
    float saldo = 0;

    public CuentaBancaria(String nombresTitular, String apellidosTitular, int númeroCuenta, TipoCuenta tipoCuenta) {
        this.nombresTitular = nombresTitular;
        this.apellidosTitular = apellidosTitular;
        this.númeroCuenta = númeroCuenta;
        this.tipoCuenta = tipoCuenta;
    }

    void imprimir() {
        System.out.println("Nombres del titular = " + nombresTitular);
        System.out.println("Apellidos del titular = " + apellidosTitular);
        System.out.println("Número de cuenta = " + númeroCuenta);
        System.out.println("Tipo de cuenta = " + tipoCuenta);
        System.out.println("Saldo = " + saldo);
    }

    void consultarSaldo() {
        System.out.println("El saldo actual es = " + saldo);
    }

    boolean consignar(int valor) {
        if (valor > 0) {
            saldo = saldo + valor;
            System.out.println("Se ha consignado $" + valor + ". Nuevo saldo: $" + saldo);
            return true;
        } else {
            System.out.println("El valor a consignar debe ser mayor que cero.");
            return false;
        }
    }

    boolean retirar(int valor) {
        if (valor > 0 && valor <= saldo) {
            saldo = saldo - valor;
            System.out.println("Se ha retirado $" + valor + ". Nuevo saldo: $" + saldo);
            return true;
        } else {
            System.out.println("El valor a retirar no es válido.");
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Apertura de cuenta bancaria:");
        System.out.print("Nombres del titular: ");
        String nombres = sc.nextLine();
        System.out.print("Apellidos del titular: ");
        String apellidos = sc.nextLine();
        System.out.print("Número de cuenta: ");
        int num = sc.nextInt();
        System.out.print("Tipo de cuenta (AHORROS o CORRIENTE): ");
        String t = sc.next();

        CuentaBancaria cuenta = new CuentaBancaria(nombres, apellidos, num, TipoCuenta.valueOf(t));

        System.out.println();
        cuenta.imprimir();

        System.out.println();
        System.out.print("Valor a consignar: ");
        int v1 = sc.nextInt();
        cuenta.consignar(v1);

        System.out.print("Valor a consignar: ");
        int v2 = sc.nextInt();
        cuenta.consignar(v2);

        System.out.print("Valor a retirar: ");
        int v3 = sc.nextInt();
        cuenta.retirar(v3);

        System.out.println();
        cuenta.consultarSaldo();
    }
}
