import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ListaDobleCircular lista = new ListaDobleCircular();
        Scanner sc = new Scanner(System.in);
        int op;

        do {
            System.out.println("\n====== MENÚ ======");
            System.out.println("1. Insertar al inicio");
            System.out.println("2. Insertar al final");
            System.out.println("3. Eliminar al inicio");
            System.out.println("4. Eliminar al final");
            System.out.println("5. Buscar");
            System.out.println("6. Imprimir");
            System.out.println("7. Salir");
            System.out.print("Opción: ");

            op = sc.nextInt();

            switch (op) {
                case 1:
                    System.out.print("Dato: ");
                    lista.insertarInicio(sc.nextInt());
                    lista.imprimir();
                    break;

                case 2:
                    System.out.print("Dato: ");
                    lista.insertarFinal(sc.nextInt());
                    lista.imprimir();
                    break;

                case 3:
                    lista.eliminarInicio();
                    lista.imprimir();
                    break;

                case 4:
                    lista.eliminarFinal();
                    lista.imprimir();
                    break;

                case 5:
                    System.out.print("Buscar: ");
                    lista.buscar(sc.nextInt());
                    break;

                case 6:
                    lista.imprimir();
                    break;

                case 7:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (op != 7);

        sc.close();
    }
}