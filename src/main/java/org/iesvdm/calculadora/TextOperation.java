package org.iesvdm.calculadora;

/**
 * Interfaz funcional para operaciones que toman una cadena y devuelven otra cadena.
 * Útil para las operaciones como upper, lower, trim, reverse, etc.
 */
@FunctionalInterface
public interface TextOperation {

    String apply(String s);

}
