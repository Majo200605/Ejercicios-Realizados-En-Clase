package herencia.persona;

public class ProfesorHora extends Profesor{
    private double horas;

    public ProfesorHora(String cedula, String nombre, String especialidad, double horas) {
        super(cedula, nombre, especialidad);
        this.horas = horas;
    }

    public double getHoras() {
        return horas;
    }

    public void setHoras(double horas) {
        this.horas = horas;
    }

    double cantidadHoras(double valorHora){
        double salario = horas * valorHora;
        return salario;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nHoras: " + horas;
    }
}
