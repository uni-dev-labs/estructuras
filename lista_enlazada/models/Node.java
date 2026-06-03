package lista_enlazada.models;

/**
 * Nodo de la lista enlazada simple.
 *
 * ┌──────────────────────────────┬────────┐
 * │  transaction (Transaccion)   │  next ─┼──► siguiente nodo
 * └──────────────────────────────┴────────┘
 *
 * Cada nodo almacena UNA transacción bancaria y una referencia
 * al siguiente nodo de la cadena. El último nodo apunta a null.
 */
public class Node {

    private Transaccion transaction; // Datos del movimiento bancario
    private Node        next;        // Enlace al siguiente nodo

    public Node(Transaccion transaction) {
        this.transaction = transaction;
        this.next        = null;
    }

    // ── Getters / Setters ─────────────────────────────────────────────────────
    public Transaccion getTransaction()   { return transaction; }
    public Node        getNext()          { return next; }
    public void        setNext(Node next) { this.next = next; }
}
