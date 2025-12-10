package org.iesvdm.calculadora;

import java.util.Map;
/**
 * Aquí guardamos predicados (funciones que devuelven true/false) sobre enteros.
 * Las claves podrían ser: "par", "primo", "multiplo5", "entre10y100".
 */
public class NumberPredicates {

    public final Map<String, NumberPredicate> predicates = Map.of(
            // par -> true si n % 2 == 0
            "par", n -> n % 2 == 0,
            // primo -> comprobación simple
            "primo", n -> {
                if (n <= 1) return false; // 0 y 1 no son primos
                for (int i = 2; i <= Math.sqrt(n); i++) // probamos divisores impares hasta la raíz cuadrada
                    if (n % i == 0) return false;
                return true;
            },
            // múltiplo de 5
            "multiplo5", n -> n % 5 == 0,
            // entre 10 y 100 (inclusive)
            "entre10y100", n -> n >= 10 && n <= 100
    );

    public boolean supports(String key) { return predicates.containsKey(key); }

    public boolean test(String key, int n) {
        return predicates.get(key).test(n);
    }

}
