package fotostudio.meniu;

import fotostudio.servicii.RaportService;

import java.util.Scanner;

public class AdminMenu {
    Scanner scanner = new Scanner(System.in);

    public void afiseaza() {
        boolean running = true;

        while (running) {
            System.out.println("1. Gestionarea înregistrărilor");
            System.out.println("2. Gestionarea datelor despre clienți");
            System.out.println("3. Gestionarea datelor despre angajați");
            System.out.println("4. Raportarea datelor studioului");
            System.out.println("0. Ieșire din program");

            int optiuneA = scanner.nextInt();
            scanner.nextLine();

            switch (optiuneA) {
                case 1:
                    InregistrareMenu dateInregistrari = new InregistrareMenu();
                    dateInregistrari.infoInregistrari();
                    break;
                case 2:
                    DespreClientMenu dateClienti = new DespreClientMenu();
                    dateClienti.infoClienti();
                    break;
                case 3:
                    DespreAngajatMenu dateAngajati = new DespreAngajatMenu();
                    dateAngajati.infoAngajati();
                    break;
                case 4:
                    RaportService raportService = new RaportService();
                    raportService.afiseazaMeniuRapoarte();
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
