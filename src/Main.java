import java.util.*;

public class Main {
    static Scanner lector = new Scanner(System.in);

    public static void main(String[] args) {
        // Crear listas con tipo String
        SingLinkedList<String> listSingle = new SingLinkedList<>();
        DobleLinkedList<String> listDouble = new DobleLinkedList<>();
        CircleLinked<String> listCircle = new CircleLinked<>();

        // Cargar datos por defecto
        loadLists(listSingle, listDouble, listCircle);

        int n;
        do {
            printMenu();
            System.out.print("Choose an option: ");
            n = lector.nextInt();
            lector.nextLine(); // limpiar buffer

            switch (n) {
                case 1:
                    opOne(listSingle);
                    break;
                case 2:
                    opTwo(listDouble);
                    break;
                case 3:
                    opThree(listCircle);
                    break;
                case 4:
                    opFour(listSingle, listDouble, listCircle);
                    break;
                case 5:
                    opFive(listDouble);
                    break;
                case 6:
                    opSix(listDouble);
                    break;
                case 7:
                    opSeven(listSingle, listDouble, listCircle);
                    break;
                case 8:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Select correct option, please!");
                    break;
            }
        } while (n != 7);
    }

    static void printMenu() {
        System.out.println("\n--- Music Menu ---");
        System.out.println("1. Register Single List");
        System.out.println("2. Register Double List");
        System.out.println("3. Register Circle list");
        System.out.println("4. Print all Lists");
        System.out.println("5. next (Double List)");
        System.out.println("6. prev (Double List)");
        System.out.println("7. Delete");
        System.out.println("8. Exit");
    }

    static void loadLists(SingLinkedList<String> listSingle, DobleLinkedList<String> listDouble, CircleLinked<String> listCircle) {
        // Lista simple
        listSingle.add("A");
        listSingle.add("B");
        listSingle.add("C");
        listSingle.add("D");
        listSingle.add("E");

        // Lista doble
        listDouble.add("1");
        listDouble.add("2");
        listDouble.add("3");
        listDouble.add("4");
        listDouble.add("5");

        // Lista circular
        listCircle.add("X");
        listCircle.add("Y");
        listCircle.add("Z");
        listCircle.add("W");
        listCircle.add("V");

        // Inicializa current al comienzo
        listDouble.resetCurrent();
    }

    static void opOne(SingLinkedList<String> listSingle) {
        System.out.print("Ingrese el dato a agregar en la lista simple: ");
        String data = lector.nextLine();
        listSingle.add(data);
        System.out.println("Dato agregado a la lista simple.");
    }

    static void opTwo(DobleLinkedList<String> listDouble) {
        System.out.print("Ingrese el dato a agregar en la lista doble: ");
        String data = lector.nextLine();
        listDouble.add(data);
        System.out.println("Dato agregado a la lista doble.");
    }

    static void opThree(CircleLinked<String> list) {
        System.out.print("Ingrese el dato a agregar en la lista circular: ");
        String data = lector.nextLine();
        list.add(data);
        System.out.println("Dato agregado a la lista circular.");
    }

    static void opFour(SingLinkedList<String> listSingle, DobleLinkedList<String> listDouble, CircleLinked<String> listCircle) {
        System.out.println("Lista Simple:");
        listSingle.print();

        System.out.println("Lista Doble (Forward):");
        listDouble.print();

        System.out.println("Lista Doble (Current): " + listDouble.getCurrent());

        System.out.println("Lista Circular:");
        listCircle.print();
    }
    static void opFive(DobleLinkedList<String> listDouble) {
        String previous = listDouble.prev();
        if (previous != null) {
            System.out.println("Nodo anterior: " + previous);
        } else {
            System.out.println("No hay nodo anterior.");
        }
    }
    static void opSix(DobleLinkedList<String> listDouble) {
        String previous = listDouble.prev();
        if (previous != null) {
            System.out.println("Nodo anterior: " + previous);
        } else {
            System.out.println("No hay nodo anterior.");
        }
    }

    static void opSeven(SingLinkedList<String> listSingle, DobleLinkedList<String> listDouble, CircleLinked<String> listCircle) {
        System.out.print("¿De cuál lista quieres eliminar un dato? (1 = Simple, 2 = Doble, 3 = Circular): ");
        int opcion = Integer.parseInt(lector.nextLine());

        System.out.print("Ingrese el dato a eliminar: ");
        String datoAEliminar = lector.nextLine();

        switch (opcion) {
            case 1:
                listSingle.delete(datoAEliminar);
                break;
            case 2:
                listDouble.delete(datoAEliminar);
                break;
            case 3:
                listCircle.delete(datoAEliminar);
                break;
            default:
                System.out.println("Opción inválida.");
        }
    }
}
