package fotostudio.servicii;

import fotostudio.model.Adresa;
import fotostudio.model.Angajat;

import java.util.*;

import static fotostudio.servicii.ValidationService.citesteIdAngajatValid;

public class InregistrareService {

    public static Adresa parseAdresa(String input) {
        String[] parts = input.split(",");

        if (parts.length != 3) {
            throw new IllegalArgumentException("Format invalid! Folosiți: oras, strada, numar");
        }

        String oras = parts[0].trim();
        String strada = parts[1].trim();
        int numar = Integer.parseInt(parts[2].trim());

        return new Adresa(oras, strada, numar);
    }

    public static Angajat alegeAngajatSpecific(Scanner scanner, List<Integer> iduriPermise, String tipAngajat, List<Angajat> listaAngajati, Angajat angajatRandom) {
        String rasp;
        while (true) {
            System.out.print("Doriți să alegeți un " + tipAngajat + " specific? (da/nu): ");
            rasp = scanner.nextLine().trim();

            if (rasp.equalsIgnoreCase("da") || rasp.equalsIgnoreCase("nu")) {
                break;
            } else {
                System.out.println("Răspuns invalid! Introduceți 'da' sau 'nu'.");
            }
        }

        if (rasp.equalsIgnoreCase("da")) {
            for (Angajat a : listaAngajati) {
                System.out.println(a.getIdAngajat() + " - " + a.getNumeA() + " " + a.getPrenumeA() + " | Experiența: " + a.getExperienta());
            }

            int idAles = citesteIdAngajatValid(scanner, iduriPermise, "Introduceți ID " + tipAngajat + " ales: ");

            return listaAngajati.stream()
                    .filter(a -> a.getIdAngajat() == idAles)
                    .findFirst()
                    .orElse(null);
        } else {
            return angajatRandom;
        }
    }

    public static int citesteOre(Scanner scanner) {
        int ore = 0;
        while (true) {
            System.out.print("Ore de filmare: ");
            if (scanner.hasNextInt()) {
                ore = scanner.nextInt();
                scanner.nextLine();

                if (ore > 0) {
                    return ore;
                } else {
                    System.out.println("Numărul de ore trebuie să fie pozitiv!");
                }
            } else {
                System.out.println("Introduceți un număr valid pentru ore!");
                scanner.nextLine();
            }
        }
    }

    public static String citesteEditare(Scanner scanner) {
        String editare;
        while (true) {
            System.out.print("Doriți editare? (da/nu): ");
            editare = scanner.nextLine().trim();

            if (editare.equals("da") || editare.equals("nu")) {
                return editare;
            } else {
                System.out.println("Răspuns invalid! Introduceți 'da' sau 'nu'.");
            }
        }
    }
}


