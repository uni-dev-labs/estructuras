package lista_enlazada;

import lista_enlazada.models.Node;
import lista_enlazada.models.Transaccion;

/**
 * Lista Enlazada Simple — aplicada al sector financiero.
 *
 * Modela el HISTORIAL DE TRANSACCIONES de una cuenta bancaria.
 * Cada nodo de la lista representa un movimiento (crédito o débito).
 *
 * ¿Por qué una lista enlazada para este caso de uso?
 *  • El número de transacciones no se conoce de antemano → tamaño dinámico.
 *  • Las transacciones llegan en orden temporal → inserción al final O(1) con tail.
 *  • Las reversiones urgentes se insertan al inicio → O(1).
 *  • Las cancelaciones son infrecuentes y se hacen por ID → búsqueda lineal aceptable.
 *
 * Estructura interna:
 *
 *  head                                              tail
 *   │                                                 │
 *   ▼                                                 ▼
 * ┌────────┬────┐   ┌────────┬────┐       ┌────────┬──────┐
 * │ TXN-01 │ ──┼──►│ TXN-02 │ ──┼──► ··· │ TXN-N  │ null │
 * └────────┴────┘   └────────┴────┘       └────────┴──────┘
 */
public class ListaEnlazadaSimple {

    private Node head;  // Primer nodo (transacción más antigua)
    private Node tail;  // Último nodo (transacción más reciente) — optimización O(1) al final
    private int  size;  // Número total de transacciones registradas

    // ── Constructor ───────────────────────────────────────────────────────────

    /** Crea un historial vacío para una cuenta bancaria. */
    public ListaEnlazadaSimple() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    // ── Consultas básicas ─────────────────────────────────────────────────────

    /** Retorna true si la cuenta no tiene ningún movimiento registrado. */
    public boolean isEmpty() {
        return head == null;
    }

    /** Retorna el número total de transacciones en el historial. */
    public int size() {
        return size;
    }

    // ── Inserción ─────────────────────────────────────────────────────────────

    /**
     * Registra una nueva transacción al FINAL del historial.
     * Caso de uso: depósito, pago, transferencia recibida.
     * Complejidad: O(1) gracias al puntero tail.
     */
    public void addTransaction(Transaccion transaction) {
        Node newNode = new Node(transaction);

        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.setNext(newNode); // El último nodo actual apunta al nuevo
            tail = newNode;        // El nuevo pasa a ser el último
        }
        size++;
    }

    /**
     * Registra una transacción al INICIO del historial (máxima prioridad).
     * Caso de uso: reversión urgente, ajuste contable prioritario.
     * Complejidad: O(1).
     */
    public void addUrgentTransaction(Transaccion transaction) {
        Node newNode = new Node(transaction);
        newNode.setNext(head);            // El nuevo nodo apunta al que antes era el primero
        head = newNode;                   // El nuevo nodo pasa a ser la cabeza

        if (tail == null) tail = newNode; // La lista estaba vacía
        size++;
    }

    /**
     * Inserta una transacción en una posición específica del historial.
     * Útil para reconstruir un historial con registros fuera de orden.
     * Complejidad: O(n).
     *
     * @param transaction Transacción a insertar.
     * @param position    Índice base 0. 0 = inicio, size() = final.
     */
    public void insertAtPosition(Transaccion transaction, int position) {
        if (position < 0 || position > size)
            throw new IndexOutOfBoundsException("Posición inválida: " + position);

        if (position == 0) {
            addUrgentTransaction(transaction);
            return;
        }
        if (position == size) {
            addTransaction(transaction);
            return;
        }

        // Recorremos hasta el nodo ANTERIOR a la posición objetivo
        Node current = head;
        for (int i = 0; i < position - 1; i++) {
            current = current.getNext();
        }

        Node newNode = new Node(transaction);
        newNode.setNext(current.getNext()); // El nuevo apunta al nodo que estaba en esa posición
        current.setNext(newNode);           // El anterior apunta al nuevo
        size++;
    }

    // ── Eliminación ───────────────────────────────────────────────────────────

    /**
     * Cancela (elimina) una transacción buscándola por su ID único.
     * Caso de uso: anulación de cargo incorrecto, fraude detectado.
     * Complejidad: O(n).
     *
     * @param id ID de la transacción a cancelar (p. ej. "TXN-0003").
     * @return true si la transacción fue encontrada y eliminada; false si no existe.
     */
    public boolean cancelTransaction(String id) {
        if (isEmpty()) return false;

        // Caso especial: la transacción a cancelar es la cabeza
        if (head.getTransaction().getId().equals(id)) {
            head = head.getNext();
            if (head == null) tail = null; // La lista quedó vacía
            size--;
            return true;
        }

        // Recorremos buscando el nodo ANTERIOR al que tiene el ID
        Node current = head;
        while (current.getNext() != null) {
            if (current.getNext().getTransaction().getId().equals(id)) {
                if (current.getNext() == tail) tail = current; // Actualizamos tail si era el último
                current.setNext(current.getNext().getNext());  // "Saltamos" el nodo a eliminar
                size--;
                return true;
            }
            current = current.getNext();
        }

        return false; // ID no encontrado
    }

    // ── Búsqueda ──────────────────────────────────────────────────────────────

    /**
     * Busca una transacción por su ID único.
     * Complejidad: O(n).
     *
     * @return La transacción encontrada, o null si no existe.
     */
    public Transaccion findById(String id) {
        Node current = head;
        while (current != null) {
            if (current.getTransaction().getId().equals(id)) {
                return current.getTransaction();
            }
            current = current.getNext();
        }
        return null;
    }

    /**
     * Retorna la transacción ubicada en la posición indicada (base 0).
     * Complejidad: O(n).
     */
    public Transaccion getAtPosition(int position) {
        if (position < 0 || position >= size)
            throw new IndexOutOfBoundsException("Posición inválida: " + position);

        Node current = head;
        for (int i = 0; i < position; i++) {
            current = current.getNext();
        }
        return current.getTransaction();
    }

    // ── Cálculos financieros ──────────────────────────────────────────────────

    /**
     * Calcula el SALDO ACTUAL sumando créditos y restando débitos.
     * Complejidad: O(n).
     *
     * @return Saldo neto en pesos colombianos (COP).
     */
    public double getBalance() {
        double balance = 0.0;
        Node current = head;
        while (current != null) {
            Transaccion t = current.getTransaction();
            if (t.getType().equals(Transaccion.CREDIT)) {
                balance += t.getAmount();
            } else {
                balance -= t.getAmount();
            }
            current = current.getNext();
        }
        return balance;
    }

    /** Suma el total de créditos del historial. */
    public double getTotalCredits() {
        double total = 0.0;
        Node current = head;
        while (current != null) {
            if (current.getTransaction().getType().equals(Transaccion.CREDIT))
                total += current.getTransaction().getAmount();
            current = current.getNext();
        }
        return total;
    }

    /** Suma el total de débitos del historial. */
    public double getTotalDebits() {
        double total = 0.0;
        Node current = head;
        while (current != null) {
            if (current.getTransaction().getType().equals(Transaccion.DEBIT))
                total += current.getTransaction().getAmount();
            current = current.getNext();
        }
        return total;
    }

    // ── Utilidades ────────────────────────────────────────────────────────────

    /** Elimina todos los movimientos del historial. */
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    /**
     * Imprime el estado de cuenta completo con formato bancario.
     *
     * Ejemplo de salida:
     *   1. [TXN-0001] CREDIT  $  2,000,000.00  Account opening — initial deposit   2026-01-15
     *   2. [TXN-0002] DEBIT   $    350,000.00  Public utilities payment — EPM      2026-01-20
     */
    public void printStatement() {
        if (isEmpty()) {
            System.out.println("  (sin movimientos registrados)");
            return;
        }

        Node current = head;
        int  number  = 1;
        while (current != null) {
            System.out.printf("  %2d. %s%n", number++, current.getTransaction());
            current = current.getNext();
        }
    }
}
