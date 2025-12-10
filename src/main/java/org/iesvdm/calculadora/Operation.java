package org.iesvdm.calculadora;

/**
 * Interfaz funcional que representa una operación entre dos números (double).
 * "Interfaz funcional" significa que SOLO tiene un método abstracto.
 * Esto permite usar lambdas para implementarla.
 */
@FunctionalInterface
public interface Operation {
    // método abstracto único: toma dos double y devuelve un double
    double apply(double a, double b);

}
