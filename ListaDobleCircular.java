public class ListaDobleCircular {

    Nodo head = null;

    public void insertarInicio(int dato) {
        Nodo nuevo = new Nodo(dato);

        if (head == null) {
            head = nuevo;
            head.siguiente = head;
            head.anterior = head;
        } else {
            Nodo ultimo = head.anterior;

            nuevo.siguiente = head;
            nuevo.anterior = ultimo;

            ultimo.siguiente = nuevo;
            head.anterior = nuevo;

            head = nuevo;
        }
    }

    public void insertarFinal(int dato) {
        Nodo nuevo = new Nodo(dato);

        if (head == null) {
            head = nuevo;
            head.siguiente = head;
            head.anterior = head;
        } else {
            Nodo ultimo = head.anterior;

            ultimo.siguiente = nuevo;
            nuevo.anterior = ultimo;

            nuevo.siguiente = head;
            head.anterior = nuevo;
        }
    }

    public void eliminarInicio() {
        if (head == null) {
            System.out.println("Lista vacía");
            return;
        }

        if (head.siguiente == head) {
            head = null;
        } else {
            Nodo ultimo = head.anterior;

            head = head.siguiente;
            head.anterior = ultimo;
            ultimo.siguiente = head;
        }
    }

    public void eliminarFinal() {
        if (head == null) {
            System.out.println("Lista vacía");
            return;
        }

        if (head.siguiente == head) {
            head = null;
        } else {
            Nodo ultimo = head.anterior;
            Nodo penultimo = ultimo.anterior;

            penultimo.siguiente = head;
            head.anterior = penultimo;
        }
    }

    public void buscar(int valor) {
        if (head == null) {
            System.out.println("No encontrado");
            return;
        }

        Nodo aux = head;

        do {
            if (aux.dato == valor) {
                System.out.println("Encontrado");
                return;
            }
            aux = aux.siguiente;
        } while (aux != head);

        System.out.println("No encontrado");
    }

    public void imprimir() {
        if (head == null) {
            System.out.println("Lista vacía");
            return;
        }

        Nodo aux = head;

        System.out.print("Lista: ");
        do {
            System.out.print(aux.dato + " <-> ");
            aux = aux.siguiente;
        } while (aux != head);

        System.out.println("(circular)");
    }
}