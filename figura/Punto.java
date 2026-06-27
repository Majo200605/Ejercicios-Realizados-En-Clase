package figura;

public class Punto implements IFigura{
    private int x;
    private int y;

    // Constructor vacío requerido por el UML (+Punto())
    public Punto() {
        this.x = 0;
        this.y = 0;
    }

    // Constructor con parámetros (+Punto(valorX: int, valorY: int))
    public Punto(int valorX, int valorY) {
        this.x = valorX;
        this.y = valorY;
    }

    public void establecerX(int valorX) { this.x = valorX; }
    public int obtenerX() { return this.x; }

    public void establecerY(int valorY) { this.y = valorY; }
    public int obtenerY() { return this.y; }

    @Override
    public double obtenerArea() {
        return 0.0;
    }

    @Override
    public double obtenerVolumen() {
        return 0.0;
    }

    @Override
    public String obtenerNombre() {
        return "Punto";
    }

    @Override
    public String toString() {
        return String.format("[%d, %d]", x, y);
    }
}
