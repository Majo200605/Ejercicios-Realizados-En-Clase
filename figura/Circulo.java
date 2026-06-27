package figura;

public class Circulo extends Punto{
    private double radio;

    // Constructor vacío (+Circulo())
    public Circulo() {
        super(); // Llama a Punto()
        this.radio = 0.0;
    }

    // Constructor con parámetros (+Circulo(x: int, y: int, valorRadio: double))
    public Circulo(int x, int y, double valorRadio) {
        super(x, y);
        this.radio = valorRadio;
    }

    public void establecerRadio(double valorRadio) {
        this.radio = valorRadio;
    }

    public double obtenerRadio() {
        return this.radio;
    }

    public double obtenerDiametro() {
        return 2 * this.radio;
    }

    public double obtenerCircunferencia() {
        return Math.PI * obtenerDiametro();
    }

    @Override
    public double obtenerArea() {
        return Math.PI * Math.pow(this.radio, 2);
    }

    @Override
    public double obtenerVolumen() {
        return 0.0;
    }

    @Override
    public String obtenerNombre() {
        return "Circulo";
    }

    @Override
    public String toString() {
        return String.format("Centro = %s; Radio = %.2f", super.toString(), radio);
    }
}
