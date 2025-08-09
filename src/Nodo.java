public class Nodo<T> {
    T data;               // Puede ser null si es nodo de enlace
    Nodo<T> next;
    Nodo<T> prev;


    public Nodo(T data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }

}
