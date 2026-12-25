package fotostudio.meniu;

import java.util.Scanner;

import static fotostudio.servicii.ValidationService.citesteOptiune;

public class UserMenu {
    Scanner scanner = new Scanner(System.in);

    public void afiseaza() {
        boolean running = true;

        while (running) {
            System.out.println("1. Vizualizarea serviciilor");
            System.out.println("2. Vizualizarea specialiștilor");
            System.out.println("0. Ieșire din program");

            int optiuneB = citesteOptiune(scanner, "Opțiunea: ");

            switch (optiuneB) {
                case 1:
                    InregistrareMenu dateInregistrari = new InregistrareMenu();
                    dateInregistrari.infoInregistrariUser();
                    break;
                case 2:
                    DespreAngajatMenu dateAngajati = new DespreAngajatMenu();
                    dateAngajati.infoAngajatiUser();
                    break;
                case 0:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opțiune invalidă. Selectați una dintre cele propuse mai sus.");
            }
        }
    }
}
