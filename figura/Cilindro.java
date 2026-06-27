package figura;

public class Cilindro extends Circulo{
    private double altura;

    // Constructor vacío (+Cilindro())
    public Cilindro() {
        super(); // Llama a Circulo()
        this.altura = 0.0;
    }

    // Constructor con parámetros (+Cilindro(x: int, y: int, radio: double, valorAltura: double))
    public Cilindro(int x, int y, double radio, double valorAltura) {
        super(x, y, radio);
        this.altura = valorAltura;
    }

    public void establecerAltura(double valorAltura) {
        this.altura = valorAltura;
    }

    public double obtenerAltura() {
        return this.altura;
    }

    @Override
    public double obtenerArea() {
        // Área superficial total: 2*pi*r*h + 2*área_base
        double areaBase = super.obtenerArea();
        double areaLateral = obtenerCircunferencia() * altura;
        return areaLateral + (2 * areaBase);
    }

    @Override
    public double obtenerVolumen() {
        // Volumen: área_base * altura
        return super.obtenerArea() * altura;
    }

    @Override
    public String obtenerNombre() {
        return "Cilindro";
    }

    @Override
    public String toString() {
        return String.format("%s; Altura = %.2f", super.toString(), altura);
    }
}
