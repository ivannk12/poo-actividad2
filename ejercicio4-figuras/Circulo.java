public class Circulo {
    int radio;

    public Circulo(int radio) {
        this.radio = radio;
    }

    double calcularÁrea() {
        return Math.PI * Math.pow(radio, 2);
    }

    double calcularPerímetro() {
        return 2 * Math.PI * radio;
    }
}
