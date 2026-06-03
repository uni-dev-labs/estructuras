package lista_enlazada.models;

/**
 * Modelo de dominio: representa una transacción bancaria.
 *
 * En el sector financiero, cada movimiento de una cuenta corriente o de ahorros
 * queda registrado como una transacción con información suficiente para
 * auditoría, conciliación y trazabilidad.
 */
public class Transaccion {

    // ── Constantes de tipo ────────────────────────────────────────────────────
    public static final String CREDIT = "CREDIT";  // Ingreso de dinero a la cuenta
    public static final String DEBIT  = "DEBIT";   // Salida de dinero de la cuenta

    // ── Atributos ─────────────────────────────────────────────────────────────
    private final String id;          // Identificador único (p. ej. "TXN-0001")
    private final String type;        // CREDIT o DEBIT
    private final double amount;      // Valor en pesos colombianos (COP)
    private final String description; // Concepto de la operación
    private final String date;        // Fecha de la transacción (YYYY-MM-DD)

    // ── Constructor ───────────────────────────────────────────────────────────
    public Transaccion(String id, String type, double amount, String description, String date) {
        this.id          = id;
        this.type        = type;
        this.amount      = amount;
        this.description = description;
        this.date        = date;
    }

    // ── Getters ───────────────────────────────────────────────────────────────
    public String getId()          { return id; }
    public String getType()        { return type; }
    public double getAmount()      { return amount; }
    public String getDescription() { return description; }
    public String getDate()        { return date; }

    /** Representación legible para imprimir en consola. */
    @Override
    public String toString() {
        return String.format("[%s] %-6s  $%,12.2f  %-35s  %s",
                id, type, amount, description, date);
    }
}
