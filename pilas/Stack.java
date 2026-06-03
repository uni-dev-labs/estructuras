package pilas;

/**
 * Pila (Stack) — estructura LIFO (Last In, First Out).
 * Implementada internamente con un arreglo de tamaño fijo.
 *
 * Analogía financiera: historial de operaciones de un cajero.
 * La última operación registrada es la primera que se puede deshacer.
 *
 *  push("OP-3") →  [ OP-1 | OP-2 | OP-3 ]  ← top
 *  pop()        →  [ OP-1 | OP-2 ]          ← top
 */
public class Stack {

    private String[] data; // Arreglo interno que almacena las operaciones
    private int top;       // Índice del elemento en la cima (-1 = vacía)

    // Constructor: define la capacidad máxima de la pila
    public Stack(int capacity) {
        this.data = new String[capacity];
        this.top  = -1;
    }

    // ── Operaciones principales ───────────────────────────────────────────────

    /** Agrega una operación a la cima de la pila. Complejidad: O(1). */
    public void push(String operation) {
        if (top == data.length - 1) {
            System.out.println("  [ERROR] Pila llena — no se puede registrar: " + operation);
            return;
        }
        data[++top] = operation;
    }

    /**
     * Elimina y retorna la operación en la cima (la más reciente).
     * Complejidad: O(1).
     */
    public String pop() {
        if (isEmpty()) {
            System.out.println("  [ERROR] Pila vacía — no hay operaciones para deshacer.");
            return null;
        }
        return data[top--];
    }

    /** Consulta la cima sin eliminarla. Complejidad: O(1). */
    public String peek() {
        if (isEmpty()) return null;
        return data[top];
    }

    /** Retorna true si no hay operaciones registradas. */
    public boolean isEmpty() {
        return top == -1;
    }

    /** Retorna el número de operaciones almacenadas. */
    public int size() {
        return top + 1;
    }
}
