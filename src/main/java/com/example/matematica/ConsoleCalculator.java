package com.example.matematica;

import java.util.Locale;
import java.util.Scanner;

/**
 * Semplice calcolatrice da terminale con due modalità:
 * - Modalità comandi (non interattiva): passare operazione e numeri come argomenti.
 *   Esempi:
 *     java -cp target\\matematica-*.jar com.example.matematica.ConsoleCalculator somma 5 3
 *     java -cp target\\matematica-*.jar com.example.matematica.ConsoleCalculator add 5 3
 *     java -cp target\\matematica-*.jar com.example.matematica.ConsoleCalculator mult 5 3
 *     java -cp target\\matematica-*.jar com.example.matematica.ConsoleCalculator div 10 2
 *     java -cp target\\matematica-*.jar com.example.matematica.ConsoleCalculator tutte 10 0
 * - Modalità interattiva: lanciare senza argomenti e seguire il menu.
 */
public class ConsoleCalculator {

    public static void main(String[] args) {
        // Forziamo il punto come separatore decimale per evitare problemi con le localizzazioni
        Locale.setDefault(Locale.US);

        // Se sono stati passati argomenti, esegui in modalità "comandi"
        if (args != null && args.length >= 3) {
            runArgsMode(args);
            return;
        }

        // Altrimenti entra in modalità interattiva a menu
        runInteractiveMode();
    }

    private static void runArgsMode(String[] args) {
        String op = normalize(args[0]);
        String aStr = args.length > 1 ? args[1] : null;
        String bStr = args.length > 2 ? args[2] : null;

        if (aStr == null || bStr == null) {
            System.out.println("Uso: ConsoleCalculator <operazione> <num1> <num2>");
            System.out.println("Operazioni: somma|add|+  sottrazione|sub|-  moltiplicazione|mult|*  divisione|div|/  tutte|all");
            return;
        }

        Float num1, num2;
        try {
            num1 = Float.parseFloat(aStr);
            num2 = Float.parseFloat(bStr);
        } catch (NumberFormatException e) {
            System.out.println("Numeri non validi. Esempio: somma 5 3");
            return;
        }

        switch (op) {
            case "somma":
            case "add":
            case "+":
                System.out.println(num1 + num2);
                break;
            case "sottrazione":
            case "sub":
            case "-":
                System.out.println(num1 - num2);
                break;
            case "moltiplicazione":
            case "mult":
            case "*":
                System.out.println(num1 * num2);
                break;
            case "divisione":
            case "div":
            case "/":
                System.out.println(num1 / num2);
                break;
            case "tutte":
            case "all":
                System.out.println("somma: " + (num1 + num2));
                System.out.println("sottrazione: " + (num1 - num2));
                System.out.println("moltiplicazione: " + (num1 * num2));
                System.out.println("divisione: " + (num1 / num2));
                break;
            default:
                System.out.println("Operazione non riconosciuta: " + args[0]);
                System.out.println("Usa: somma|add|+  sottrazione|sub|-  moltiplicazione|mult|*  divisione|div|/  tutte|all");
        }
    }

    private static void runInteractiveMode() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== Calcolatrice da Terminale ===");
            System.out.println("Operazioni disponibili:");
            System.out.println("1) Somma");
            System.out.println("2) Sottrazione");
            System.out.println("3) Moltiplicazione");
            System.out.println("4) Divisione");
            System.out.println("5) Tutte (somma, sottrazione, moltiplicazione, divisione)");
            System.out.println("Digita 'q' per uscire in qualunque momento.\n");

            while (true) {
                String op = prompt(scanner, "Seleziona operazione (1-5): ");
                if (op.equalsIgnoreCase("q")) break;

                int choice;
                try {
                    choice = Integer.parseInt(op.trim());
                    if (choice < 1 || choice > 5) {
                        System.out.println("Scelta non valida. Inserisci un numero tra 1 e 5.\n");
                        continue;
                    }
                } catch (NumberFormatException nfe) {
                    System.out.println("Inserisci un numero valido (1-5) oppure 'q' per uscire.\n");
                    continue;
                }

                Float num1 = readFloat(scanner, "Inserisci il primo numero: ");
                if (num1 == null) break; // 'q'
                Float num2 = readFloat(scanner, "Inserisci il secondo numero: ");
                if (num2 == null) break; // 'q'

                switch (choice) {
                    case 1 -> System.out.println("Risultato (somma): " + (num1 + num2));
                    case 2 -> System.out.println("Risultato (sottrazione): " + (num1 - num2));
                    case 3 -> System.out.println("Risultato (moltiplicazione): " + (num1 * num2));
                    case 4 -> System.out.println("Risultato (divisione): " + (num1 / num2));
                    case 5 -> {
                        System.out.println("somma: " + (num1 + num2));
                        System.out.println("sottrazione: " + (num1 - num2));
                        System.out.println("moltiplicazione: " + (num1 * num2));
                        System.out.println("divisione: " + (num1 / num2));
                    }
                    default -> System.out.println("Scelta non valida.");
                }

                System.out.println();
                String cont = prompt(scanner, "Vuoi eseguire un'altra operazione? (s/n): ");
                if (cont.equalsIgnoreCase("q") || cont.equalsIgnoreCase("n") || cont.equalsIgnoreCase("no")) {
                    break;
                }
                System.out.println();
            }
        }

        System.out.println("Uscita dalla calcolatrice. A presto!");
    }

    private static String normalize(String s) {
        return s == null ? "" : s.trim().toLowerCase(Locale.ROOT);
    }

    private static String prompt(Scanner scanner, String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    private static Float readFloat(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String line = scanner.nextLine();
            if (line.equalsIgnoreCase("q")) return null;
            try {
                return Float.parseFloat(line.trim());
            } catch (NumberFormatException ex) {
                System.out.println("Valore non valido. Inserisci un numero (usa il punto per i decimali) oppure 'q' per uscire.");
            }
        }
    }
}