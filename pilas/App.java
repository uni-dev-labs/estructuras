package pilas;

/**
 * CASO DE ESTUDIO — SECTOR FINANCIERO
 * Pila aplicada al sistema de DESHACER operaciones de un cajero bancario.
 *
 * Escenario: el cajero registra pagos y transferencias.
 * Si comete un error, puede deshacer la última operación (LIFO).
 */
public class App {

    public static void main(String[] args) {

        System.out.println("══════════════════════════════════════════");
        System.out.println("  BANCO SANTOTOMÁS — Sistema de Cajero");
        System.out.println("  Estructura de datos: Pila (Stack)");
        System.out.println("══════════════════════════════════════════\n");

        Stack historial = new Stack(10);

        // ── 1. Registrar operaciones (push) ───────────────────────────────────
        System.out.println("── 1. REGISTRANDO OPERACIONES ──");

        historial.push("PAGO    | $350,000  | Servicios públicos EPM");
        historial.push("DEPÓSITO| $2,000,000| Consignación en efectivo");
        historial.push("TRANSF  | $500,000  | Transferencia a Bancolombia");

        System.out.println("  Operaciones registradas: " + historial.size());
        System.out.println();

        // ── 2. Consultar la última operación (peek) ───────────────────────────
        System.out.println("── 2. ÚLTIMA OPERACIÓN REGISTRADA (peek) ──");
        System.out.println("  → " + historial.peek());
        System.out.println();

        // ── 3. Deshacer operaciones (pop) ─────────────────────────────────────
        System.out.println("── 3. DESHACIENDO OPERACIONES (pop) ──");

        System.out.println("  Deshaciendo: " + historial.pop());
        System.out.println("  Deshaciendo: " + historial.pop());
        System.out.println("  Operaciones restantes: " + historial.size());
        System.out.println();

        // ── 4. Pila vacía ─────────────────────────────────────────────────────
        System.out.println("── 4. VACIANDO LA PILA ──");

        historial.pop(); // Última operación
        historial.pop(); // Intento sobre pila vacía → error controlado
        System.out.println("  ¿Pila vacía? → " + historial.isEmpty());

        System.out.println("\n══════════════════════════════════════════");
    }
}
