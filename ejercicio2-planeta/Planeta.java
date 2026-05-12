import java.util.Scanner;

public class Planeta {
    enum TipoPlaneta { GASEOSO, TERRESTRE, ENANO }

    String nombre;
    int cantidadSatélites;
    double masa;
    double volumen;
    int diámetro;
    int distanciaSol;
    TipoPlaneta tipo;
    boolean esObservable;

    public Planeta(String nombre, int cantidadSatélites, double masa, double volumen,
                   int diámetro, int distanciaSol, TipoPlaneta tipo, boolean esObservable) {
        this.nombre = nombre;
        this.cantidadSatélites = cantidadSatélites;
        this.masa = masa;
        this.volumen = volumen;
        this.diámetro = diámetro;
        this.distanciaSol = distanciaSol;
        this.tipo = tipo;
        this.esObservable = esObservable;
    }

    void imprimir() {
        System.out.println("Nombre del planeta = " + nombre);
        System.out.println("Cantidad de satélites = " + cantidadSatélites);
        System.out.println("Masa (kg) = " + masa);
        System.out.println("Volumen (km3) = " + volumen);
        System.out.println("Diámetro (km) = " + diámetro);
        System.out.println("Distancia al sol (millones de km) = " + distanciaSol);
        System.out.println("Tipo de planeta = " + tipo);
        System.out.println("Es observable = " + esObservable);
    }

    double calcularDensidad() {
        return masa / volumen;
    }

    boolean esPlanetaExterior() {
        // El cinturón de asteroides termina en 3.4 UA. 1 UA = 149.6 millones de km.
        return distanciaSol > 3.4 * 149.6;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Datos del primer planeta:");
        System.out.print("Nombre: ");
        String n1 = sc.nextLine();
        System.out.print("Cantidad de satélites: ");
        int sat1 = sc.nextInt();
        System.out.print("Masa (kg): ");
        double m1 = sc.nextDouble();
        System.out.print("Volumen (km3): ");
        double v1 = sc.nextDouble();
        System.out.print("Diámetro (km): ");
        int d1 = sc.nextInt();
        System.out.print("Distancia al sol (millones de km): ");
        int dist1 = sc.nextInt();
        System.out.print("Tipo (GASEOSO, TERRESTRE o ENANO): ");
        String t1 = sc.next();
        System.out.print("Es observable a simple vista (true o false): ");
        boolean obs1 = sc.nextBoolean();
        sc.nextLine();

        System.out.println("Datos del segundo planeta:");
        System.out.print("Nombre: ");
        String n2 = sc.nextLine();
        System.out.print("Cantidad de satélites: ");
        int sat2 = sc.nextInt();
        System.out.print("Masa (kg): ");
        double m2 = sc.nextDouble();
        System.out.print("Volumen (km3): ");
        double v2 = sc.nextDouble();
        System.out.print("Diámetro (km): ");
        int d2 = sc.nextInt();
        System.out.print("Distancia al sol (millones de km): ");
        int dist2 = sc.nextInt();
        System.out.print("Tipo (GASEOSO, TERRESTRE o ENANO): ");
        String t2 = sc.next();
        System.out.print("Es observable a simple vista (true o false): ");
        boolean obs2 = sc.nextBoolean();

        Planeta p1 = new Planeta(n1, sat1, m1, v1, d1, dist1, TipoPlaneta.valueOf(t1), obs1);
        Planeta p2 = new Planeta(n2, sat2, m2, v2, d2, dist2, TipoPlaneta.valueOf(t2), obs2);

        System.out.println();
        p1.imprimir();
        System.out.println("Densidad = " + p1.calcularDensidad());
        System.out.println("Es planeta exterior = " + p1.esPlanetaExterior());

        System.out.println();
        p2.imprimir();
        System.out.println("Densidad = " + p2.calcularDensidad());
        System.out.println("Es planeta exterior = " + p2.esPlanetaExterior());
    }
}
