public class SingLinkedList<T> {
    private Nodo<T> head = null;

    public void add(T data) {
        Nodo<T> newNodo = new Nodo<>(data);

        if (head == null) {
            head = newNodo;
        } else {
            Nodo<T> current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNodo;
        }
    }

    public void print() {
        Nodo<T> current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public boolean searchData(T value) {
        Nodo<T> current = head;
        while (current != null) {
            if (current.data.equals(value)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public int size() {
        Nodo<T> current = head;
        int count = 0;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    public void delete(T value) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head.data.equals(value)) {
            head = head.next;
            System.out.println("Element deleted");
            return;
        }

        Nodo<T> current = head;
        while (current.next != null) {
            if (current.next.data.equals(value)) {
                current.next = current.next.next;
                System.out.println("Element deleted");
                return;
            }
            current = current.next;
        }

        System.out.println("Element not found");
    }

    public void printValue(T value) {
        Nodo<T> current = head;
        while (current != null) {
            if (current.data.equals(value)) {
                System.out.println(current.data.toString());
                return;
            }
            current = current.next;
        }
        System.out.println("Element not found");
    }
}
