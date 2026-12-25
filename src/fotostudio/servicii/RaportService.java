package fotostudio.servicii;

import fotostudio.enumerari.TipPersoana;
import fotostudio.model.Inregistrare;
import fotostudio.repository.InregistrareDAO;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.*;

public class RaportService {

    private final InregistrareDAO dao = new InregistrareDAO();

    public void exportaRaportTxt(int luna) {
        int anulCurent = LocalDate.now().getYear();

        LocalDate start = LocalDate.of(anulCurent, luna, 1);
        LocalDate end = start.withDayOfMonth(start.lengthOfMonth());
        List<Inregistrare> lista = dao.getByInterval(start, end);

        double incasari = 0;
        int nrEvenimente = 0;
        int nrStudio = 0;
        int nrExterior = 0;
        int clientiFizici = 0;
        int clientiJuridici = 0;

        Set<Integer> clientiUnici = new HashSet<>();

        for (Inregistrare i : lista) {
            incasari += i.getPretFinal();
            clientiUnici.add(i.getClient().getIdClient());

            if (i.getClient().getTipPers() == TipPersoana.FIZICA) {
                clientiFizici++;
            } else {
                clientiJuridici++;
            }

            switch (i.getTip()) {
                case EVENIMENT:
                    nrEvenimente++;
                    break;
                case STUDIO:
                    nrStudio++;
                    break;
                case EXTERIOR:
                    nrExterior++;
                    break;
            }
        }

        String numeLuna = Month.of(luna).getDisplayName(TextStyle.FULL, new Locale("ro", "RO"));
        numeLuna = numeLuna.substring(0, 1).toUpperCase() + numeLuna.substring(1);

        String numeFisier = "Raport_" + numeLuna + "_" + anulCurent + ".txt";

        try (FileWriter fileWriter = new FileWriter(numeFisier);
             PrintWriter printWriter = new PrintWriter(fileWriter)) {

            printWriter.println("================================================================================");
            printWriter.println("                        RAPORT FINANCIAR ȘI OPERAȚIONAL                         ");
            printWriter.println("                            FOTO STUDIO - ANUL " + anulCurent);
            printWriter.println("================================================================================");
            printWriter.println("Generat la: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            printWriter.println("Perioada selectată: LUNA " + numeLuna.toUpperCase() + " (" + start + " -> " + end + ")\n");

            printWriter.println("1. REZUMAT FINANCIAR");
            printWriter.println("--------------------------------------------------------------------------------");
            printWriter.printf("   Total Încasări:                          %.2f MDL\n", incasari);
            printWriter.println("   Monedă de referință:                     MDL (Leu Moldovenesc)\n");

            printWriter.println("2. REPARTIZAREA SERVICIILOR (VOLUM ACTIVITATE)");
            printWriter.println("--------------------------------------------------------------------------------");
            printWriter.println("   [+] Sesiuni Filmare la Evenimente          " + nrEvenimente + " contracte");
            printWriter.println("   [+] Sesiuni Foto în Studio:                " + nrStudio + " sesiuni");
            printWriter.println("   [+] Sesiuni Foto în Exterior:              " + nrExterior + " sesiuni");
            printWriter.println("   -----------------------------------------------------------------------------");
            printWriter.println("   Total Servicii Prestate:                  " + (nrEvenimente + nrStudio + nrExterior) + " activități\n");

            printWriter.println("3. ANALIZĂ CLIENȚI");
            printWriter.println("--------------------------------------------------------------------------------");
            printWriter.println("   Total Clienți Unici:                      " + clientiUnici.size() + " persoane/companii");
            printWriter.println("   [-] Clienți Persoane Fizice:              " + clientiFizici);
            printWriter.println("   [-] Clienți Persoane Juridice (B2B):       " + clientiJuridici + "\n");

            printWriter.println("================================================================================");
            printWriter.println("                       SFÂRȘIT RAPORT - GENERAT AUTOMAT                         ");
            printWriter.println("================================================================================");

            System.out.println("Succes! Raportul pentru luna " + numeLuna + " a fost salvat în fișierul: " + numeFisier);

        } catch (IOException e) {
            System.out.println("Eroare la scrierea în fișier: " + e.getMessage());
        }
    }

    public void afiseazaMeniuRapoarte() {
        Scanner scanner = new Scanner(System.in);
        int optiune;

        do {
            System.out.println("\n------- MENIU RAPOARTE -------");
            System.out.println("1. Ianuarie      7. Iulie");
            System.out.println("2. Februarie     8. August");
            System.out.println("3. Martie        9. Septembrie");
            System.out.println("4. Aprilie      10. Octombrie");
            System.out.println("5. Mai          11. Noiembrie");
            System.out.println("6. Iunie        12. Decembrie");
            System.out.println("0. Înapoi la Admin Menu");
            System.out.print("Alegeți luna pentru export: ");

            try {
                optiune = scanner.nextInt();

                if (optiune >= 1 && optiune <= 12) {
                    exportaRaportTxt(optiune);
                } else if (optiune == 13) {
                    System.out.println("\nSe exportă rapoartele pentru tot anul...");
                    for (int m = 1; m <= 12; m++) {
                        exportaRaportTxt(m);
                    }
                    System.out.println("Toate cele 12 rapoarte au fost exportate cu succes!");
                } else if (optiune == 0) {
                    System.out.println("Ieșire din meniul de export.");
                } else {
                    System.out.println("Opțiune invalidă! Alegeți un număr între 0 și 13.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Eroare: Introduceți un număr valid!");
                scanner.next();
                optiune = -1;
            }
        } while (optiune != 0);
    }
}