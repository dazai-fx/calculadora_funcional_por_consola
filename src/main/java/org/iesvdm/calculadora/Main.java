package org.iesvdm.calculadora;

import java.util.Scanner;

/**
 * Clase principal que implementa el REPL (Read-Eval-Print Loop) por consola.
 * Se encarga de parsear la entrada, delegar en las clases de lógica, y mostrar resultados.
 */
public class Main {

    public static void main(String[] args) {
        // instancias de las clases que contienen la lógica
        Calculator calc = new Calculator();
        TextProcessor textOps = new TextProcessor();
        NumberPredicates preds = new NumberPredicates();

        Scanner sc = new Scanner(System.in);
        System.out.println("Calculadora funcional. Escribe exit para salir.");

        while (true) {
            System.out.print("> ");
            String line = sc.nextLine().trim();

            //  comandos para salir
            if (line.equalsIgnoreCase("exit") || line.equalsIgnoreCase("salir")) {
                System.out.println("Adiós.");
                break;
            }

            // Separar entrada
            String[] parts = line.split(" ", 3); // máximo 3 partes
            if (parts.length < 2) {
                System.out.println("Formato inválido. Ej: + 3 5");
                continue;
            }

            String op = parts[0];

            // OPERACIONES NUMÉRICAS
            if (calc.supports(op)) {
                if (parts.length != 3) {
                    System.out.println("Formato inválido. Ej: + 3 5");
                    continue;
                }
                try {
                    double a = Double.parseDouble(parts[1]);
                    double b = Double.parseDouble(parts[2]);
                    double result = calc.execute(op, a, b);
                    System.out.println("= " + result);
                } catch (NumberFormatException e) {
                    System.out.println("Error: los operandos deben ser números.");
                } catch (ArithmeticException e) {
                    System.out.println("Error: " + e.getMessage());
                }
                continue;
            }

            // OPERACIONES DE TEXTO
            if (textOps.supports(op)) {
                String text = line.substring(op.length()).trim();
                System.out.println(textOps.execute(op, text));
                continue;
            }

            // PREDICADOS
            if (preds.supports(op)) {
                try {
                    int n = Integer.parseInt(parts[1]);
                    boolean r = preds.test(op, n);
                    System.out.println(r ? "Verdadero" : "Falso");
                } catch (NumberFormatException e) {
                    System.out.println("Error: se esperaba un número.");
                }
                continue;
            }

            System.out.println("Operación no soportada.");
        }

    }

}
