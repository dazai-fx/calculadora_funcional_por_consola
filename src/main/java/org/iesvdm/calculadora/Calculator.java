package org.iesvdm.calculadora;

import java.util.Map;
/**
 * Clase que contiene el mapa de operaciones numéricas y los métodos para ejecutarlas.
 * Separa la lógica de la interfaz (consola) — así la clase solo sabe "ejecutar operaciones".
 */
public class Calculator {

    // Mapa que relaciona la clave de la operación (p.ej. "+", "add") con su implementación.
    // Map.of crea un mapa inmutable en una sola línea.
    private final Map<String, Operation> operations = Map.of(
            //suma
            "+", (a, b) -> a + b,
            "add", (a, b) -> a + b,
            // resta
            "-", (a, b) -> a - b,
            "sub", (a, b) -> a - b,
            // multiplicación
            "*", (a, b) -> a * b,
            "mul", (a, b) -> a * b,
            //división (verificamos el divisor para evitar división por cero)
            "/", (a, b) -> {
                if (b == 0) {
                    // Lanzamos una excepción para que quien llame sepa del problema.
                    throw new ArithmeticException("División entre cero");
                }
                return a / b;
            },
            "div", (a, b) -> {
                if (b == 0) {
                    throw new ArithmeticException("División entre cero");
                }
                return a / b;
            }
    );

    // comprueba si una clave de operación está soportada
    public boolean supports(String op) {
        return operations.containsKey(op);
    }

    // ejecuta la operación (suponiendo que existe)
    public double execute(String op, double a, double b) {
        return operations.get(op).apply(a, b);
    }
}
