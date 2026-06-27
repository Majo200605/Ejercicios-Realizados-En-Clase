package herencia.explicacion;

public class ClaseC extends ClaseB{

    private int aC;

    public ClaseC(int aA, int bA, int aB, int aC){
        super(aA, bA, aB);
        System.out.println("Constructor de la clase C");
    }

    @Override
    public void mostrarDatos(){
        super.mostrarDatos();
        System.out.println("aC: " +aC);
    }
}
