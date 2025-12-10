package org.iesvdm.calculadora;

import java.util.Map;
/**
 * Clase que contiene las operaciones sobre cadenas (upper, lower, reverse, length, trim).
 * De nuevo: la clase solo sabe ejecutar operaciones sobre texto.
 */
public class TextProcessor {
    // Mapa de operaciones de texto. Cada valor es una TextOperation (una lambda o referencia a método).
    private final Map<String, TextOperation> operations = Map.of(
            // referencia a método: String::toUpperCase es equivalente a (s) -> s.toUpperCase()
            "upper", String::toUpperCase,
            // referencia a método
            "lower", String::toLowerCase,
            // lambda para invertir la cadena
            "reverse", s -> new StringBuilder(s).reverse().toString(),
            // devolvemos la longitud como cadena (porque todas las operaciones devuelven String)
            "length", s -> String.valueOf(s.length()),
            // referencia a método para trim
            "trim", String::trim
    );

    public boolean supports(String op) {
        return operations.containsKey(op);
    }

    public String execute(String op, String text) {
        return operations.get(op).apply(text);
    }

}
