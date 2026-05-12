import java.util.Scanner;

public class Automovil {
    enum TipoCombustible { GASOLINA, BIOETANOL, DIESEL, BIODIESEL, GAS_NATURAL }
    enum TipoAutomovil { CIUDAD, SUBCOMPACTO, COMPACTO, FAMILIAR, EJECUTIVO, SUV }
    enum TipoColor { BLANCO, NEGRO, ROJO, NARANJA, AMARILLO, VERDE, AZUL, VIOLETA }

    String marca;
    int modelo;
    int motor;
    TipoCombustible tipoCombustible;
    TipoAutomovil tipoAutomóvil;
    int númeroPuertas;
    int cantidadAsientos;
    int velocidadMáxima;
    TipoColor color;
    int velocidadActual = 0;

    public Automovil(String marca, int modelo, int motor, TipoCombustible tipoCombustible,
                     TipoAutomovil tipoAutomóvil, int númeroPuertas, int cantidadAsientos,
                     int velocidadMáxima, TipoColor color) {
        this.marca = marca;
        this.modelo = modelo;
        this.motor = motor;
        this.tipoCombustible = tipoCombustible;
        this.tipoAutomóvil = tipoAutomóvil;
        this.númeroPuertas = númeroPuertas;
        this.cantidadAsientos = cantidadAsientos;
        this.velocidadMáxima = velocidadMáxima;
        this.color = color;
    }

    String getMarca() { return marca; }
    int getModelo() { return modelo; }
    int getMotor() { return motor; }
    TipoCombustible getTipoCombustible() { return tipoCombustible; }
    TipoAutomovil getTipoAutomóvil() { return tipoAutomóvil; }
    int getNúmeroPuertas() { return númeroPuertas; }
    int getCantidadAsientos() { return cantidadAsientos; }
    int getVelocidadMáxima() { return velocidadMáxima; }
    TipoColor getColor() { return color; }
    int getVelocidadActual() { return velocidadActual; }

    void setMarca(String marca) { this.marca = marca; }
    void setModelo(int modelo) { this.modelo = modelo; }
    void setMotor(int motor) { this.motor = motor; }
    void setTipoCombustible(TipoCombustible t) { this.tipoCombustible = t; }
    void setTipoAutomóvil(TipoAutomovil t) { this.tipoAutomóvil = t; }
    void setNúmeroPuertas(int n) { this.númeroPuertas = n; }
    void setCantidadAsientos(int n) { this.cantidadAsientos = n; }
    void setVelocidadMáxima(int v) { this.velocidadMáxima = v; }
    void setColor(TipoColor c) { this.color = c; }
    void setVelocidadActual(int v) { this.velocidadActual = v; }

    void acelerar(int incremento) {
        if (velocidadActual + incremento > velocidadMáxima) {
            System.out.println("No se puede acelerar, se supera la velocidad máxima.");
        } else {
            velocidadActual = velocidadActual + incremento;
            System.out.println("Velocidad actual: " + velocidadActual + " km/h");
        }
    }

    void desacelerar(int decremento) {
        if (velocidadActual - decremento < 0) {
            System.out.println("No se puede desacelerar, la velocidad quedaría negativa.");
        } else {
            velocidadActual = velocidadActual - decremento;
            System.out.println("Velocidad actual: " + velocidadActual + " km/h");
        }
    }

    void frenar() {
        velocidadActual = 0;
        System.out.println("Velocidad actual: 0 km/h");
    }

    double calcularTiempoLlegada(double distanciaKm) {
        return distanciaKm / velocidadActual;
    }

    void imprimir() {
        System.out.println("Marca = " + marca);
        System.out.println("Modelo = " + modelo);
        System.out.println("Motor (litros) = " + motor);
        System.out.println("Tipo de combustible = " + tipoCombustible);
        System.out.println("Tipo de automóvil = " + tipoAutomóvil);
        System.out.println("Número de puertas = " + númeroPuertas);
        System.out.println("Cantidad de asientos = " + cantidadAsientos);
        System.out.println("Velocidad máxima = " + velocidadMáxima);
        System.out.println("Color = " + color);
        System.out.println("Velocidad actual = " + velocidadActual);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Datos del automóvil:");
        System.out.print("Marca: ");
        String marca = sc.nextLine();
        System.out.print("Modelo (año): ");
        int modelo = sc.nextInt();
        System.out.print("Motor (litros): ");
        int motor = sc.nextInt();
        System.out.print("Tipo de combustible (GASOLINA, BIOETANOL, DIESEL, BIODIESEL o GAS_NATURAL): ");
        String tc = sc.next();
        System.out.print("Tipo de automóvil (CIUDAD, SUBCOMPACTO, COMPACTO, FAMILIAR, EJECUTIVO o SUV): ");
        String ta = sc.next();
        System.out.print("Número de puertas: ");
        int puertas = sc.nextInt();
        System.out.print("Cantidad de asientos: ");
        int asientos = sc.nextInt();
        System.out.print("Velocidad máxima (km/h): ");
        int vMax = sc.nextInt();
        System.out.print("Color (BLANCO, NEGRO, ROJO, NARANJA, AMARILLO, VERDE, AZUL o VIOLETA): ");
        String c = sc.next();

        Automovil auto = new Automovil(marca, modelo, motor,
            TipoCombustible.valueOf(tc),
            TipoAutomovil.valueOf(ta),
            puertas, asientos, vMax,
            TipoColor.valueOf(c));

        System.out.println();
        auto.imprimir();

        System.out.println();
        auto.setVelocidadActual(100);
        System.out.println("Velocidad actual: 100 km/h");
        auto.acelerar(20);
        auto.desacelerar(50);
        auto.frenar();
    }
}
