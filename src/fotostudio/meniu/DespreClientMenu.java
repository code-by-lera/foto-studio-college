package fotostudio.meniu;

import fotostudio.enumerari.TipPersoana;
import fotostudio.model.Client;
import fotostudio.repository.ClientDAO;

import java.util.List;
import java.util.Scanner;

import static fotostudio.servicii.ValidationService.*;

public class DespreClientMenu {
    Scanner scanner = new Scanner(System.in);

    public void infoClienti(){
        ClientDAO dao = new ClientDAO();
        boolean running = true;

        while (running) {
            System.out.println("1. Căutarea informației");
            System.out.println("2. Modificarea bazei de date");
            System.out.println("0. Revenire la Admin Menu");

            int optiune1 = citesteOptiune(scanner, "Opțiunea: ");

            switch (optiune1) {
                case 1:
                    System.out.println("1. Afișare toți");
                    System.out.println("2. Căutare după criterii");

                    int optiune2 = citesteOptiune(scanner, "Opțiunea: ");

                    switch (optiune2) {
                        case 1:
                            System.out.println("\n--------------------------------- LISTA CLIENȚI ---------------------------------");
                            List<Client> lista = dao.afisareToti();
                            if (lista.isEmpty()) System.out.println("Baza de date este goală.");
                            else lista.forEach(System.out::println);
                            break;
                        case 2:
                            System.out.println("1. Căutare după id-ul clientului");
                            System.out.println("2. Cautare dupa nume și prenume");
                            System.out.println("3. Căutare după număr de telefon");
                            System.out.println("4. Căutare după poșta electronică");

                            int optiune3 = citesteOptiune(scanner, "Opțiunea: ");

                            switch (optiune3) {
                                case 1:
                                    int idCautat = citesteOptiune(scanner, "Introduceți ID-ul spre căutare: ");
                                    Client cId = dao.gasireDupaId(idCautat);
                                    System.out.println(cId != null ? cId : "Clientul cu id-ul " + idCautat + " nu a fost găsit.");
                                    break;
                                case 2:
                                    System.out.println("Căutare după nume și prenume");
                                    String n = citesteNumeValid(scanner, "Nume: ");
                                    String p = citesteNumeValid(scanner, "Prenume: ");
                                    Client cNume = dao.gasireDupaNumePrenume(n, p);
                                    System.out.println(cNume != null ? cNume : "Clientul nu a fost găsit.");
                                    break;
                                case 3:
                                    String tel = citesteTelefonValid(scanner, "Introduceți numărul de telefon: ");
                                    Client cTel = dao.gasireDupaTelefon(tel);
                                    System.out.println(cTel != null ? cTel : "Clientul nu a fost găsit.");
                                    break;
                                case 4:
                                    String email = citesteGmailValid(scanner, "Introduceți poșta electronică: ");
                                    Client cEmail = dao.gasireDupaEmail(email);
                                    System.out.println(cEmail != null ? cEmail : "Clientul nu a fost găsit.");
                                    break;
                                default :
                                    System.out.print("Opțiunea dată nu există. Alegeți între cele 4 posibile.");
                            }
                    }
                    break;
                case 2:
                    System.out.println("1. Crearea unui client nou");
                    System.out.println("2. Modificarea datelor unui client");
                    System.out.println("3. Ștergerea unui client");

                    int optiune4 = citesteOptiune(scanner, "Opțiunea: ");

                    switch (optiune4) {
                        case 1:
                            String nume = citesteNumeValid(scanner, "Nume: ");
                            String prenume = citesteNumeValid(scanner, "Prenume: ");
                            String tel = citesteTelefonValid(scanner, "Telefon: ");
                            String email = citesteGmailValid(scanner, "Email: ");
                            TipPersoana tip;
                            while (true) {
                                System.out.print("Tip (FIZICA/JURIDICA): ");
                                try {
                                    tip = TipPersoana.valueOf(scanner.nextLine().trim().toUpperCase());
                                    break;
                                } catch (IllegalArgumentException e) {
                                    System.out.println("Tip invalid! Introduceți exact fizica sau juridica.");
                                }
                            }
                            Client nou = new Client(0, nume, prenume, tel, email, tip);
                            int idGenerat = dao.adaugareNoua(nou);

                            if (idGenerat == -1) {
                                System.out.println("Eroare la adăugare client!");
                                break;
                            }
                            nou.setIdClient(idGenerat);
                            break;
                        case 2:
                            System.out.print("Introduceți ID-ul clientului de modificat: ");
                            int idMod = scanner.nextInt();
                            scanner.nextLine();
                            Client cMod = dao.gasireDupaId(idMod);

                            if (cMod != null) {
                                System.out.println("\nClient găsit: " + cMod.getNumeC() + " " + cMod.getPrenumeC());
                                System.out.println("Ce doriți să modificați?");
                                System.out.println("1. Nume");
                                System.out.println("2. Prenume");
                                System.out.println("3. Telefon");
                                System.out.println("4. Email");
                                System.out.println("5. Tip Persoană (FIZICA/JURIDICA)");
                                System.out.println("0. Anulează");

                                int optiune5 = citesteOptiune(scanner, "Opțiunea: ");

                                switch (optiune5) {
                                    case 1:
                                        System.out.print("Nume nou: ");
                                        cMod.setNumeC(citesteNumeValid(scanner, "Nume nou: "));
                                        break;
                                    case 2:
                                        cMod.setPrenumeC(citesteNumeValid(scanner, "Prenume nou: "));
                                        break;
                                    case 3:
                                        cMod.setTelefonC(citesteTelefonValid(scanner, "Telefon nou: "));
                                        break;
                                    case 4:
                                        cMod.setEmail(citesteGmailValid(scanner, "Email nou: "));
                                        break;
                                    case 5:
                                        while (true) {
                                            System.out.print("Tip nou (FIZICA/JURIDICA): ");
                                            try {
                                                cMod.setTipPers(TipPersoana.valueOf(scanner.nextLine().trim().toUpperCase()));
                                                break;
                                            } catch (IllegalArgumentException e) {
                                                System.out.println("Tip invalid! Introduceți exact fizica sau juridica.");
                                            }
                                        }
                                        break;
                                    case 0:
                                        System.out.println("Modificare anulată.");
                                        continue; // Sare peste dao.modificare
                                    default:
                                        System.out.println("Optiunea dată nu există. Alegeți dintre cele 5 posibile.");
                                }
                                dao.modificare(cMod);

                            } else {
                                System.out.println("Clientul cu ID-ul " + idMod + " nu a fost găsit.");
                            }
                            break;
                        case 3:
                            int idSterge = citesteOptiune(scanner, "ID-ul clientului de șters: ");
                            dao.stergereDezactivata(idSterge);
                            break;
                        default :
                            System.out.print("Optiune invalidă.");
                    }
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Opțiune invalidă.");
            }
        }
    }
}
