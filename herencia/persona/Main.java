package herencia.persona;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String cedula = null, nombre, universidad, carrera, especialidad, tesis;
        int opc;
        double valorHora;

        List<Persona> listado = new ArrayList<Persona>();
        do {
            menu();
            System.out.println("Ingrese una opción: ");
            opc = Integer.parseInt(sc.nextLine());

            switch (opc){
                case 1:{
                    System.out.println("Ingrese la cedula: ");
                    cedula = sc.nextLine();
                    System.out.println("Ingrese el nombre: ");
                    nombre = sc.nextLine();
                    System.out.println("Ingrese la universidad: ");
                    universidad = sc.nextLine();
                    System.out.println("Ingrese la carrera: ");
                    carrera = sc.nextLine();

                    listado.add(new AlumnoPregrado(cedula, nombre, universidad, carrera));
                }break;
                case 2:{
                    System.out.println("Ingrese la cedula: ");
                    cedula = sc.nextLine();
                    System.out.println("Ingrese el nombre: ");
                    nombre = sc.nextLine();
                    System.out.println("Ingrese la universidad: ");
                    universidad = sc.nextLine();
                    System.out.println("Ingrese la tesis: ");
                    tesis = sc.nextLine();

                    listado.add(new AlumnoMagister(cedula, nombre, universidad, tesis));
                }break;
                case 3: {
                    System.out.println("Ingrese la cedula: ");
                    cedula = sc.nextLine();
                    System.out.println("Ingrese el nombre: ");
                    nombre = sc.nextLine();
                    System.out.println("Ingrese la especialidad: ");
                    especialidad = sc.nextLine();
                    System.out.println("Ingrese el valor de horas: ");
                    double horas = Double.parseDouble(sc.nextLine());
                    listado.add(new ProfesorHora(cedula, nombre, especialidad, horas));
                }
                case 4:{
                    for (Persona p : listado) {
                        System.out.println(p);
                    }
                }break;
                case 5:{
                    for (int i = 0; i < listado.size(); i++) {
                        System.out.println(listado.get(i));
                    }
                }
                case 6:{
                    for (Persona p : listado) {
                        if (p instanceof ProfesorHora) {
                            System.out.println(p);
                        }
                    }
                }
                case 7:{
                    Iterator<Persona> it = listado.iterator();
                    while (it.hasNext()) {
                        Persona p = it.next();
                        if (p instanceof ProfesorHora) {
                            System.out.println(p);
                        }
                    }
                }
                case 8: {
                    System.out.println("¿Cual es el valor por hora?: ");
                    valorHora = Double.parseDouble(sc.nextLine());

                    double totalPagado = 0;

                    System.out.println("----- NOMINA -----");

                    for (Persona p : listado) {
                        if (p instanceof ProfesorHora) {
                            ProfesorHora ph = (ProfesorHora) p;

                            double salario = ph.cantidadHoras(valorHora);

                            System.out.println("Cedula: " + ph.getCedula());
                            System.out.println("Nombre: " + ph.getNombre());
                            System.out.println("Horas: " + ph.getHoras());  
                            System.out.println("Salario: " + salario);
                            System.out.println("------------------------");

                            totalPagado += salario;
                        }
                    }

                    System.out.println("TOTAL PAGADO: " + totalPagado);
                } break;
            }

        }while (opc != 9);
    }
    public static void menu(){
        System.out.println("1. Ingresar aliumno pregrado");
        System.out.println("2. Ingresar alumno magister");
        System.out.println("3. Ingresar profesor hora");
        System.out.println("4. Mostrar todo el listado");
        System.out.println("5. Mostrar Alumno pregrado");
        System.out.println("6. Mostrar Alumno magister");
        System.out.println("7. Mostrar profesor hora");
        System.out.println("8. Pagar nomina");
        System.out.println("9. Salir");
    }
}
