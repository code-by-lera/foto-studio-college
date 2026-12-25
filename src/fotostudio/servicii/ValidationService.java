package fotostudio.servicii;

import fotostudio.model.Adresa;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class ValidationService {

    public static int citesteOptiune(Scanner scanner, String mesajPrompt) {
        while (true) {
            System.out.print(mesajPrompt);
            if (scanner.hasNextInt()) {
                int numar = scanner.nextInt();
                scanner.nextLine();
                return numar;
            } else {
                System.out.println("Date invalide. Mai verificați încă o dată.");
                scanner.nextLine();
            }
        }
    }

    public static boolean valideazaNumePrenume(String text) {
        if (text == null || text.trim().isEmpty()) { return false; }
        String regex = "^[A-ZĂÂÎȘȚ][a-zăâîșț-]+(?:\\s[A-ZĂÂÎȘȚ][a-zăâîșț-]+)*$";
        return text.matches(regex);
    }

    public static String citesteNumeValid(Scanner scanner, String mesajPrompt) {
        while (true) {
            System.out.print(mesajPrompt);
            String input = scanner.nextLine().trim();
            if (valideazaNumePrenume(input)) {
                return input;
            } else {
                System.out.println("Eroare: Introduceți datele corect!");
            }
        }
    }

    public static boolean valideazaTelefonMoldova(String telefon) {
        if (telefon == null || telefon.trim().isEmpty()) { return false; }
        String regex = "^\\+373[0-9]{8}$";
        return telefon.matches(regex);
    }

    public static String citesteTelefonValid(Scanner scanner, String mesajPrompt) {
        while (true) {
            System.out.print(mesajPrompt);
            String input = scanner.nextLine().trim();

            if (valideazaTelefonMoldova(input)) {
                return input;
            } else {
                System.out.println("Eroare: Respectați formatul +373XXXXXXXX!");
            }
        }
    }

    public static boolean valideazaGmail(String email) {
        if (email == null || email.trim().isEmpty()) { return false; }
        String regex = "^[a-zA-Z0-9._%+-]+@gmail\\.com$";
        return email.matches(regex);
    }

    public static String citesteGmailValid(Scanner scanner, String mesajPrompt) {
        while (true) {
            System.out.print(mesajPrompt);
            String input = scanner.nextLine().trim();

            if (valideazaGmail(input)) {
                return input;
            } else {
                System.out.println("Eroare: Email invalid! Respectați: exemplu@gmail.com");
            }
        }
    }

    public static int citesteIdAngajatValid(Scanner scanner, List<Integer> iduriPermise, String mesajPrompt) {
        int id = -1;
        while (true) {
            System.out.print(mesajPrompt);

            if (scanner.hasNextInt()) {
                id = scanner.nextInt();
                scanner.nextLine();

                if (iduriPermise.contains(id)) {
                    return id;
                } else {
                    System.out.println("ID invalid! Alegeți din cele permise.");
                }
            } else {
                System.out.println("Introduceți un număr valid pentru ID!");
                scanner.nextLine();
            }
        }
    }

    public static Adresa citesteAdresaValida(Scanner scanner) {
        String doarLitereRegex = "^[a-zA-ZăâîșțĂÂÎȘȚ\\s-]+$";

        String oras;
        while (true) {
            System.out.print("Oraș: ");
            oras = scanner.nextLine().trim();

            if (oras.isEmpty()) {
                System.out.println("Eroare: Completați numele orașului sau satului.");
            } else if (!oras.matches(doarLitereRegex)) {
                System.out.println("Eroare: Orașul trebuie să conțină doar litere.");
            } else {
                oras = oras.substring(0, 1).toUpperCase() + oras.substring(1).toLowerCase();
                break;
            }
        }

        String strada;
        while (true) {
            System.out.print("Stradă: str. ");
            strada = scanner.nextLine().trim();

            String stradaLower = strada.toLowerCase();

            if (strada.isEmpty()) {
                System.out.println("Eroare: Numele străzii nu poate fi lăsat gol!");
            } else if (stradaLower.startsWith("str.") || stradaLower.startsWith("strada ") || stradaLower.equals("str")) {
                System.out.println("Eroare: Nu scrieți 'str.' sau 'strada'! Prefixul este automat.");
            } else if (!strada.matches(doarLitereRegex)) {
                System.out.println("Eroare: Numele străzii trebuie să conțină doar litere!");
            } else {
                strada = "str. " + strada.substring(0, 1).toUpperCase() + strada.substring(1);
                break;
            }
        }

        int numar = 0;
        while (true) {
            System.out.print("Numărul adresei: ");
            if (scanner.hasNextInt()) {
                numar = scanner.nextInt();
                scanner.nextLine();
                if (numar >= 0) { break; }
                System.out.println("Eroare: Numărul nu poate fi negativ!");
            } else {
                System.out.println("Eroare: Introduceți un număr valid!");
                scanner.nextLine();
            }
        }
        return new Adresa(oras, strada, numar);
    }

    public static LocalDate citesteData(Scanner sc, String mesaj) {
        while (true) {
            System.out.print(mesaj);
            String input = sc.next();
            try {
                return LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println("ATENȚIE! Format invalid! Rspectați (yyyy-mm-dd)");
            }
        }
    }
}
