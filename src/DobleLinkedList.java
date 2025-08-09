public class DobleLinkedList<T> {
    private Nodo<T> head = null;
    private Nodo<T> tail = null;
    private Nodo<T> current = null; // Nodo actual para navegación

    // Agregar al final de la lista
    public void add(T data) {
        Nodo<T> newNodo = new Nodo<>(data);

        if (head == null) {
            head = newNodo;
            tail = newNodo;
        } else {
            tail.next = newNodo;
            newNodo.prev = tail;
            tail = newNodo;
        }
    }
    // Imprimir desde el inicio hasta el final
    public void print() {
        Nodo<T> temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }


    // Inicializar current al principio de la lista
    public void resetCurrent() {
        current = head;
    }

    // Mover current al siguiente nodo y devolver su dato
    public T next() {
        if (current == null) {
            return null; // No hay nodo actual
        }
        if (current.next != null) {
            current = current.next;
            return current.data;
        } else {
            return null; // No hay siguiente nodo
        }
    }

    // Mover current al nodo anterior y devolver su dato
    public T prev() {
        if (current == null) {
            return null; // No hay nodo actual
        }
        if (current.prev != null) {
            current = current.prev;
            return current.data;
        } else {
            return null; // No hay nodo previo
        }
    }

    // Obtener dato del nodo current sin moverlo
    public T getCurrent() {
        if (current != null) {
            return current.data;
        }
        return null;
    }


    // Imprimir desde el final hasta el inicio
    public void printBackward() {
        Nodo<T> temp = tail;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
        System.out.println();
    }

    // Eliminar un elemento (solo un método necesario)
    public void delete(T data) {
        Nodo<T> temp = head;

        while (temp != null) {
            if (temp.data.equals(data)) {
                if (temp.prev != null) {
                    temp.prev.next = temp.next;
                } else {
                    head = temp.next;
                }

                if (temp.next != null) {
                    temp.next.prev = temp.prev;
                } else {
                    tail = temp.prev;
                }

                // Si current apunta al nodo eliminado, moverlo
                if (current == temp) {
                    current = temp.next != null ? temp.next : temp.prev;
                }

                System.out.println("Nodo eliminado: " + temp.data);
                return;
            }
            temp = temp.next;
        }

        System.out.println("Nodo con dato " + data + " no encontrado.");
    }
}
