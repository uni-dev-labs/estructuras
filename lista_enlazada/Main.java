package lista_enlazada;

import lista_enlazada.models.Transaccion;

/**
 * ══════════════════════════════════════════════════════════════════════════════
 *  CASO DE ESTUDIO — SECTOR FINANCIERO
 *  Lista Enlazada Simple aplicada a un Sistema de Gestión de Transacciones
 * ══════════════════════════════════════════════════════════════════════════════
 *
 *  Escenario:
 *  ----------
 *  El Banco SantoTomás necesita gestionar el historial de movimientos de la
 *  cuenta de ahorros N.° 4412-0087 del cliente Carlos Durán. Cada movimiento
 *  (depósito, retiro, pago, transferencia) se almacena como un nodo en una
 *  lista enlazada simple, conservando el orden cronológico de las operaciones.
 *
 *  ¿Por qué lista enlazada y no un arreglo?
 *  -----------------------------------------
 *  • Las transacciones llegan de forma continua → tamaño dinámico (no fijo).
 *  • Se insertan al final en O(1), sin necesidad de desplazar elementos.
 *  • Las reversiones urgentes se insertan al inicio en O(1).
 *  • La memoria se asigna a demanda, sin desperdiciar espacio.
 */
public class Main {

    // ── Separadores visuales para la consola ──────────────────────────────────
    private static final String DOUBLE_LINE = "══════════════════════════════════════════════════════════════";
    private static final String SINGLE_LINE = "──────────────────────────────────────────────────────────────";

    public static void main(String[] args) {

        printHeader();

        // ── 1. Creación del historial ─────────────────────────────────────────
        section("1. APERTURA DEL HISTORIAL DE LA CUENTA");

        ListaEnlazadaSimple history = new ListaEnlazadaSimple();

        System.out.println("  Se crea el historial para la cuenta N.° 4412-0087.");
        System.out.println("  ¿Historial vacío? → " + history.isEmpty());
        System.out.println();

        // ── 2. Registro de transacciones normales ─────────────────────────────
        section("2. REGISTRO DE MOVIMIENTOS");

        history.addTransaction(new Transaccion(
                "TXN-0001", Transaccion.CREDIT, 2_000_000.00,
                "Apertura de cuenta — depósito inicial", "2026-01-15"));

        history.addTransaction(new Transaccion(
                "TXN-0002", Transaccion.DEBIT, 350_000.00,
                "Pago de servicios públicos — EPM", "2026-01-20"));

        history.addTransaction(new Transaccion(
                "TXN-0003", Transaccion.CREDIT, 4_500_000.00,
                "Transferencia nómina — Empresa XYZ", "2026-02-01"));

        history.addTransaction(new Transaccion(
                "TXN-0004", Transaccion.DEBIT, 1_200_000.00,
                "Pago cuota crédito hipotecario", "2026-02-05"));

        history.addTransaction(new Transaccion(
                "TXN-0005", Transaccion.DEBIT, 80_000.00,
                "Retiro cajero automático — Tunja Centro", "2026-02-10"));

        System.out.println("  Se registraron " + history.size() + " transacciones.");
        System.out.println();
        printState(history);

        // ── 3. Reversión urgente (inserción al inicio) ────────────────────────
        section("3. REVERSIÓN URGENTE — INSERCIÓN AL INICIO");

        System.out.println("  El área de fraudes detectó un cargo no reconocido.");
        System.out.println("  Se registra una reversión CON PRIORIDAD al inicio del historial.");
        System.out.println();

        history.addUrgentTransaction(new Transaccion(
                "REV-0001", Transaccion.CREDIT, 80_000.00,
                "REVERSIÓN — cargo no reconocido TXN-0005", "2026-02-10"));

        printState(history);

        // ── 4. Búsqueda de una transacción por ID ────────────────────────────
        section("4. BÚSQUEDA POR ID DE TRANSACCIÓN");

        String searchId = "TXN-0003";
        System.out.println("  Buscando la transacción con ID: " + searchId);
        Transaccion found = history.findById(searchId);

        if (found != null) {
            System.out.println("  ✔ Encontrada → " + found);
        } else {
            System.out.println("  ✘ No se encontró ninguna transacción con ese ID.");
        }

        // Búsqueda fallida
        String missingId = "TXN-9999";
        System.out.println();
        System.out.println("  Buscando la transacción con ID: " + missingId);
        Transaccion notFound = history.findById(missingId);
        System.out.println("  " + (notFound != null ? "✔ Encontrada" : "✘ No encontrada — ID inexistente."));

        // ── 5. Cancelación de una transacción por ID ─────────────────────────
        section("5. CANCELACIÓN DE TRANSACCIÓN");

        String cancelId = "TXN-0002";
        System.out.println("  El cliente solicita la anulación del cargo: " + cancelId);
        boolean cancelled = history.cancelTransaction(cancelId);
        System.out.println("  ¿Transacción cancelada? → " + (cancelled ? "SÍ ✔" : "NO ✘"));
        System.out.println();
        printState(history);

        // ── 6. Consulta de saldo y resumen financiero ────────────────────────
        section("6. RESUMEN FINANCIERO — ESTADO DE CUENTA");

        System.out.printf("  %-30s  $%,14.2f%n", "Total créditos:",    history.getTotalCredits());
        System.out.printf("  %-30s  $%,14.2f%n", "Total débitos:",     history.getTotalDebits());
        System.out.println("  " + SINGLE_LINE.substring(0, 48));
        System.out.printf("  %-30s  $%,14.2f%n", "Saldo disponible:", history.getBalance());
        System.out.println();

        // ── 7. Limpieza del historial ─────────────────────────────────────────
        section("7. CIERRE — LIMPIEZA DEL HISTORIAL");

        history.clear();
        System.out.println("  Historial eliminado de memoria.");
        System.out.println("  ¿Historial vacío? → " + history.isEmpty());
        System.out.println("  Total de transacciones: " + history.size());
        System.out.println();
        System.out.println(DOUBLE_LINE);
        System.out.println("  FIN DEL CASO DE ESTUDIO");
        System.out.println(DOUBLE_LINE);
    }

    // ── Métodos auxiliares de presentación ────────────────────────────────────

    private static void printHeader() {
        System.out.println(DOUBLE_LINE);
        System.out.println("  BANCO SANTO TOMÁS  —  Sistema de Gestión de Transacciones");
        System.out.println("  Estructura de datos: Lista Enlazada Simple");
        System.out.println("  Cuenta N.° 4412-0087  —  Cliente: Carlos Durán");
        System.out.println(DOUBLE_LINE);
        System.out.println();
    }

    private static void section(String title) {
        System.out.println(SINGLE_LINE);
        System.out.println("  " + title);
        System.out.println(SINGLE_LINE);
    }

    private static void printState(ListaEnlazadaSimple history) {
        System.out.println("  Estado actual del historial (" + history.size() + " movimientos):");
        System.out.println();
        history.printStatement();
        System.out.println();
    }
}
