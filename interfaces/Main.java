package interfaces;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<IAnimal>animals = new ArrayList<IAnimal>();

        Scanner sc = new Scanner(System.in);
        String nombre;
        int opc;
        do {
            menu();
            System.out.println("Ingrese una opción: ");
            opc = Integer.parseInt(sc.nextLine());

            switch (opc){

                case 1:{

                    System.out.println("Ingrese el nombre del perro: ");
                    nombre = sc.nextLine();

                    animals.add(new Perro(nombre));

                }break;

                case 2:{
                    System.out.println("Ingrese el nombre del gato: ");
                    nombre = sc.nextLine();

                    animals.add(new Gato(nombre));
                }break;

                case 3:{
                    System.out.println("Lista de Todos los Animales");
                    for (IAnimal a : animals){
                        Animal animal = (Animal) a;
                        System.out.println("\nTipo Animal: " + animal.tipoAnimal() + " | Nombre: " + animal.getNombre() + " hace " + animal.comunicarse());
                    }
                }break;

                case 4:{
                    System.out.println("Lista de Perros");
                    for (IAnimal a : animals) {
                        if (a instanceof Perro) {
                            Animal p = (Animal) a;
                            System.out.println("\nTipo Animal: " + p.tipoAnimal() + " | Nombre: " + p.getNombre() + " hace " + p.comunicarse());
                        }
                    }
                }break;

                case 5:{
                    System.out.println("Lista de Gatos");
                    for (IAnimal a : animals) {
                        if (a instanceof Gato) {
                            Animal g = (Animal) a;
                            System.out.println("\nTipo Animal: " + g.tipoAnimal() + " | Nombre: " + g.getNombre() + " hace " + g.comunicarse());
                        }
                    }
                }break;

            }
        }while (opc != 6);
    }
    public static void menu(){
        System.out.println("\n****** Menu ******");
        System.out.println("1. Ingrese Perro");
        System.out.println("2. Ingrese Gato");
        System.out.println("3. Mostrar lista");
        System.out.println("4. Mostrar perros");
        System.out.println("5. Mostrar gatos");
        System.out.println("6. Salir");
    }
}
