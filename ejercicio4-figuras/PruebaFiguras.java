import java.util.Scanner;

public class PruebaFiguras {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Círculo:");
        System.out.print("Ingrese el radio (cm): ");
        int radio = sc.nextInt();
        Circulo c = new Circulo(radio);
        System.out.println("Área del círculo = " + c.calcularÁrea());
        System.out.println("Perímetro del círculo = " + c.calcularPerímetro());

        System.out.println("Rectángulo:");
        System.out.print("Ingrese la base (cm): ");
        int baseR = sc.nextInt();
        System.out.print("Ingrese la altura (cm): ");
        int alturaR = sc.nextInt();
        Rectangulo r = new Rectangulo(baseR, alturaR);
        System.out.println("Área del rectángulo = " + r.calcularÁrea());
        System.out.println("Perímetro del rectángulo = " + r.calcularPerímetro());

        System.out.println("Cuadrado:");
        System.out.print("Ingrese el lado (cm): ");
        int lado = sc.nextInt();
        Cuadrado cu = new Cuadrado(lado);
        System.out.println("Área del cuadrado = " + cu.calcularÁrea());
        System.out.println("Perímetro del cuadrado = " + cu.calcularPerímetro());

        System.out.println("Triángulo rectángulo:");
        System.out.print("Ingrese la base (cm): ");
        int baseT = sc.nextInt();
        System.out.print("Ingrese la altura (cm): ");
        int alturaT = sc.nextInt();
        TrianguloRectangulo t = new TrianguloRectangulo(baseT, alturaT);
        System.out.println("Área del triángulo = " + t.calcularÁrea());
        System.out.println("Hipotenusa = " + t.calcularHipotenusa());
        System.out.println("Perímetro del triángulo = " + t.calcularPerímetro());
        t.determinarTipoTriángulo();
    }
}
