import java.util.Scanner;

public class Persona {
    String nombre;
    String apellidos;
    String númeroDocumentoIdentidad;
    int añoNacimiento;

    public Persona(String nombre, String apellidos, String númeroDocumentoIdentidad, int añoNacimiento) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.númeroDocumentoIdentidad = númeroDocumentoIdentidad;
        this.añoNacimiento = añoNacimiento;
    }

    void imprimir() {
        System.out.println("Nombre = " + nombre);
        System.out.println("Apellidos = " + apellidos);
        System.out.println("Número de documento de identidad = " + númeroDocumentoIdentidad);
        System.out.println("Año de nacimiento = " + añoNacimiento);
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Datos de la primera persona:");
        System.out.print("Nombre: ");
        String n1 = sc.nextLine();
        System.out.print("Apellidos: ");
        String a1 = sc.nextLine();
        System.out.print("Número de documento: ");
        String d1 = sc.nextLine();
        System.out.print("Año de nacimiento: ");
        int y1 = sc.nextInt();
        sc.nextLine();

        System.out.println("Datos de la segunda persona:");
        System.out.print("Nombre: ");
        String n2 = sc.nextLine();
        System.out.print("Apellidos: ");
        String a2 = sc.nextLine();
        System.out.print("Número de documento: ");
        String d2 = sc.nextLine();
        System.out.print("Año de nacimiento: ");
        int y2 = sc.nextInt();

        Persona p1 = new Persona(n1, a1, d1, y1);
        Persona p2 = new Persona(n2, a2, d2, y2);

        System.out.println();
        p1.imprimir();
        p2.imprimir();
    }
}
