import java.util.*;

public class CircleLinked<T> {
    private Nodo<T> head = null;
    private Nodo<T> current = null;
    private int size = 0;

    public void add(T data) {
        Nodo<T> newNodo = new Nodo<>(data);
        if (head == null) {
            head = newNodo;
            head.next = head;
            head.prev = head;
            current = head;
        } else {
            Nodo<T> tail = head.prev;
            newNodo.next = head;
            newNodo.prev = tail;
            tail.next = newNodo;
            head.prev = newNodo;
            current = newNodo;
        }
        size++;
    }

    public void print() {
        if (size == 0) {
            System.out.println("No data registers");
            return;
        }
        System.out.println("Circular list (Original Order):");
        Nodo<T> currentS = head;
        do {
            System.out.println(currentS.data.toString());
            currentS = currentS.next;
        } while (currentS != head);
    }

    public void next() {
        if (current != null) {
            current = current.next;
            System.out.println("Now playing: " + current.data);
        } else {
            System.out.println("List is empty.");
        }
    }

    public void prev() {
        if (current != null) {
            current = current.prev;
            System.out.println("Now playing: " + current.data);
        } else {
            System.out.println("List is empty.");
        }
    }

    public void aleatory() {
        if (size == 0) {
            System.out.println("List is empty.");
            return;
        }

        // Copiamos los datos en una lista temporal
        ArrayList<T> dataList = new ArrayList<>();
        Nodo<T> temp = head;
        do {
            dataList.add(temp.data);
            temp = temp.next;
        } while (temp != head);

        // Mezclamos la lista
        Collections.shuffle(dataList, new Random());

        // Mostramos la lista en orden aleatorio
        System.out.println("Circular list (Aleatory Mode):");
        for (T data : dataList) {
            System.out.println(data);
        }
    }

    public void delete(T value) {
        if (size == 0) {
            System.out.println("No data registers!!");
            return;
        }

        Nodo<T> temp = head;
        int count = 0;

        do {
            if (temp.data.equals(value)) {
                if (size == 1) {
                    head = null;
                    current = null;
                } else {
                    temp.prev.next = temp.next;
                    temp.next.prev = temp.prev;

                    if (temp == head) {
                        head = temp.next;
                    }
                    if (temp == current) {
                        current = temp.next;
                    }
                }

                size--;
                System.out.println("Deleted: " + value);
                return;
            }

            temp = temp.next;
            count++;
        } while (temp != head && count < size);

        System.out.println("Data not found: " + value);
    }
}
