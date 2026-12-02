// @author Loran Mahmoud
// @version 1.2
import java.util.Scanner;

public class Taschenrechner {

    private static char operator;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        zeigeKopfzeile();

        while (running) {

            System.out.print("Gib die erste Zahl ein (oder q zum Beenden): ");
            double a;
            if (scanner.hasNextDouble()) {
                a = scanner.nextDouble();
            } else {
                String input = scanner.next();
                if (input.equalsIgnoreCase("q")) {
                    running = false;
                    continue;
                }
                zeigeFehler("Ungültige Zahl!");
                scanner.nextLine();
                continue;
            }

            System.out.print("Gib einen Operator ein (+, -, *, /, ^, %, r = Wurzel, ! = Fakultät) oder q zum Beenden: ");
            String opInput = scanner.next();

            if (opInput.equalsIgnoreCase("q")) {
                running = false;
                continue;
            }

            if (opInput.length() != 1) {
                zeigeFehler("Ungültiger Operator!");
                scanner.nextLine();
                continue;
            }

            operator = opInput.toLowerCase().charAt(0);

            double b = 0;
            if (operator != 'r' && operator != '!') {
                System.out.print("Gib die zweite Zahl ein: ");
                if (scanner.hasNextDouble()) {
                    b = scanner.nextDouble();
                } else {
                    String input = scanner.next();
                    if (input.equalsIgnoreCase("q")) {
                        running = false;
                        continue;
                    }
                    zeigeFehler("Ungültige Zahl!");
                    scanner.nextLine();
                    continue;
                }
            }

            double ergebnis;
            switch (operator) {
                case '+' -> ergebnis = a + b;
                case '-' -> ergebnis = a - b;
                case '*' -> ergebnis = a * b;
                case '/' -> {
                    if (b == 0) {
                        zeigeFehler("Division durch null ist nicht möglich!");
                        continue;
                    }
                    ergebnis = a / b;
                }
                case '^' -> ergebnis = Math.pow(a, b);
                case '%' -> {
                    if (b == 0) {
                        zeigeFehler("Modulo mit null ist nicht möglich!");
                        continue;
                    }
                    ergebnis = a % b;
                }
                case 'r' -> {
                    if (a < 0) {
                        zeigeFehler("Wurzel aus negativen Zahlen ist nicht möglich!");
                        continue;
                    }
                    else {
                        ergebnis = Math.pow(a, 0.5);
                    }
                }
                case '!' -> {
                    if (a == 0) {
                        ergebnis = 1;
                    }
                    else if (a < 0) {
                        zeigeFehler("Fakultät nur mit ganzen Zahlen");
                        continue;
                    }
                    else {
                        ergebnis = 1;
                        for (int i = 1; i<=a; i++)
                            ergebnis *= i;
                    }
                }
                default -> {
                    zeigeFehler("Ungültiger Operator!");
                    scanner.nextLine();
                    continue;
                }
            }
            zeigeErgebnis(ergebnis);
        }

        scanner.close();
        System.out.println("Taschenrechner beendet");
    }

    private static void zeigeKopfzeile() {
        System.out.println("--------------------");
        System.out.println("   TASCHENRECHNER   ");
        System.out.println("--------------------");
        System.out.println();
        System.out.println("Drücke q, um das Programm zu beenden");
    }

    private static void zeigeFehler(String meldung) {
        System.out.println(meldung);
        System.out.println();
    }

    private static void zeigeErgebnis(double ergebnis) {
        String trennlinie = "--------------------------------";
        System.out.println(trennlinie);
        System.out.println("Ergebnis: " + ergebnis);
        System.out.println(trennlinie);
        System.out.println();
    }
}
