package org.iesvdm.calculadora;


/**
 * Interfaz funcional para "predicados" sobre enteros.
 * Un predicado devuelve true o false según la condición que implemente.
 */
@FunctionalInterface
public interface NumberPredicate {

    Boolean test(int n);

}
