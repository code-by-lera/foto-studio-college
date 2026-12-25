package fotostudio.meniu;

import fotostudio.model.Angajat;
import fotostudio.repository.AngajatDAO;

import java.util.List;
import java.util.Scanner;

import static fotostudio.servicii.ValidationService.*;

public class DespreAngajatMenu {
    Scanner scanner = new Scanner(System.in);
    AngajatDAO dao = new AngajatDAO();

    public void infoAngajati() {
        boolean running = true;

        while (running) {
            System.out.println("1. Căutarea informației");
            System.out.println("2. Modificarea bazei de date");
            System.out.println("0. Revenire la Admin Menu");

            int optiune1 = citesteOptiune(scanner, "Opțiunea: ");

            switch (optiune1) {
                case 1:
                    System.out.println("1. Afișare toți");
                    System.out.println("2. Afisare fotografi");
                    System.out.println("3. Afișare videografi");
                    System.out.println("4. Afisare administrație");
                    System.out.println("0. Revenire la Admin Menu");

                    int optiune2 = citesteOptiune(scanner, "Opțiunea: ");

                    switch (optiune2) {
                        case 1:
                            System.out.println("\n--------------------------------- LISTA ANGAJAȚI ---------------------------------");
                            List<Angajat> lista = dao.afisareToti();
                            if (lista.isEmpty()) System.out.println("Baza de date este goală.");
                            else lista.forEach(System.out::println);
                            break;
                        case 2:
                            System.out.println("1. Afișare toți fotografii");
                            System.out.println("2. Afisare dupa experiență");

                            int optiune3 = citesteOptiune(scanner, "Opțiunea: ");

                            switch (optiune3) {
                                case 1:
                                    List<Angajat> listaFotografi = dao.afisareDupaFunctie("fotograf");

                                    if (listaFotografi.isEmpty()) System.out.println("Nu există rezultate.");
                                    else listaFotografi.forEach(System.out::println);
                                    break;
                                case 2:
                                    int exp1 = citesteOptiune(scanner, "Introduceți experiența care doriți: ");

                                    List<Angajat> listaFotografiExp = dao.afisareDupaFunctieSiExperienta("fotograf", exp1);

                                    if (listaFotografiExp.isEmpty()) System.out.println("Nu există rezultate.");
                                    else listaFotografiExp.forEach(System.out::println);
                                    break;
                                default:
                                    System.out.print("Opțiune invalidă. Introduceți una dintre cele 2 posibile.");
                            }
                            break;
                        case 3:
                            System.out.println("1. Afișare toți videografi");
                            System.out.println("2. Afisare dupa experiență");

                            int optiune4 = citesteOptiune(scanner, "Opțiunea: ");

                            switch (optiune4) {
                                case 1:
                                    List<Angajat> listaVideografi = dao.afisareDupaFunctie("videograf");

                                    if (listaVideografi.isEmpty()) System.out.println("Nu există rezultate.");
                                    else listaVideografi.forEach(System.out::println);
                                    break;
                                case 2:
                                    int exp2 = citesteOptiune(scanner, "Introduceți experiența care doriți: ");

                                    List<Angajat> listaVideografiExp = dao.afisareDupaFunctieSiExperienta("videograf", exp2);
                                    if (listaVideografiExp.isEmpty()) System.out.println("Nu există rezultate.");
                                    else listaVideografiExp.forEach(System.out::println);
                                    break;
                                default:
                                    System.out.print("Opțiune invalidă. Introduceți una dintre cele 2 posibile.");
                            }
                            break;
                        case 4:
                            List<Angajat> listaAdmin = dao.afisareDupaFunctie("admin");

                            if (listaAdmin.isEmpty()) System.out.println("Nu există administratori.");
                            else listaAdmin.forEach(System.out::println);
                            break;
                    }
                    break;
                case 2:
                    System.out.println("1. Crearea unui angajat nou");
                    System.out.println("2. Modificarea datelor unui angajat");
                    System.out.println("3. Ștergerea unui angajat");

                    int optiune5 = citesteOptiune(scanner, "Opțiunea: ");

                    switch (optiune5) {
                        case 1:
                            String nume = citesteNumeValid(scanner, "Nume: ");
                            String prenume = citesteNumeValid(scanner, "Prenume: ");
                            String functia = citesteNumeValid(scanner, "Funcția: ");
                            String tel = citesteTelefonValid(scanner, "Telefon: ");
                            int experienta = citesteOptiune(scanner, "Experiența: ");

                            Angajat nou = new Angajat(0, nume, prenume, functia, tel, experienta);
                            dao.adaugare(nou);
                            break;
                        case 2:
                            int idMod = citesteOptiune(scanner, "Introduceți ID-ul angajatului de modificat: ");
                            Angajat aMod = dao.gasireDupaId(idMod);

                            if (aMod != null) {
                                System.out.println("\nAngajat găsit: " + aMod.getNumeA() + " " + aMod.getPrenumeA());
                                System.out.println("Ce doriți să modificați?");
                                System.out.println("1. Nume");
                                System.out.println("2. Prenume");
                                System.out.println("3. Funcția");
                                System.out.println("4. Telefon");
                                System.out.println("5. Experiența");
                                System.out.println("0. Anulează");

                                int optiune6 = citesteOptiune(scanner, "Opțiunea: ");

                                switch (optiune6) {
                                    case 1:
                                        aMod.setNumeA(citesteNumeValid(scanner, "Nume nou: "));
                                        break;
                                    case 2:
                                        aMod.setPrenumeA(citesteNumeValid(scanner, "Prenume nou: "));
                                        break;
                                    case 3:
                                        aMod.setFunctie(citesteNumeValid(scanner, "Funcție nouă: "));
                                        break;
                                    case 4:
                                        aMod.setTelefonA(citesteTelefonValid(scanner, "Telefon nou: "));
                                        break;
                                    case 5:
                                        aMod.setExperienta(citesteOptiune(scanner, "Experiență nouă: "));
                                        break;
                                    case 0:
                                        System.out.println("Modificare anulată.");
                                        continue; // Sare peste dao.modificare
                                    default:
                                        System.out.println("Optiunea dată nu există. Alegeți dintre cele 5 posibile.");
                                }
                                dao.modificare(aMod);

                            } else {
                                System.out.println("Angajatul cu ID-ul " + idMod + " nu a fost găsit.");
                            }
                            break;
                        case 3:
                            int idSterge = citesteOptiune(scanner, "ID-ul angajatului de șters: ");
                            dao.stergere(idSterge);
                            break;
                        default:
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

    public void infoAngajatiUser() {
        boolean running = true;

        while (running) {
            System.out.println("1. Afisare fotografi");
            System.out.println("2. Afișare videografi");
            System.out.println("0. Ieșire la User Menu");

            int optiune7 = citesteOptiune(scanner, "Opțiunea: ");

            switch (optiune7) {
                case 1:
                    System.out.println("1. Afișare toți fotografii");
                    System.out.println("2. Afisare dupa experiență");

                    int optiune8 = citesteOptiune(scanner, "Opțiunea: ");

                    switch (optiune8) {
                        case 1:
                            List<Angajat> listaFotografi = dao.afisareDupaFunctieUser("fotograf");

                            if (listaFotografi.isEmpty()) System.out.println("Nu există rezultate.");
                            else listaFotografi.forEach(System.out::println);
                            break;
                        case 2:
                            int exp1 = citesteOptiune(scanner, "Introduceți experiența care doriți: ");

                            List<Angajat> listaFotografiExp = dao.afisareDupaFunctieSiExperientaUser("fotograf", exp1);

                            if (listaFotografiExp.isEmpty()) System.out.println("Nu există rezultate.");
                            else listaFotografiExp.forEach(System.out::println);
                            break;
                        default:
                            System.out.print("Opțiune invalidă. Introduceți una dintre cele 2 posibile.");
                    }
                    break;
                case 2:
                    System.out.println("1. Afișare toți videografi");
                    System.out.println("2. Afisare dupa experiență");

                    int optiune9 = citesteOptiune(scanner, "Opțiunea: ");

                    switch (optiune9) {
                        case 1:
                            List<Angajat> listaVideografi = dao.afisareDupaFunctieUser("videograf");

                            if (listaVideografi.isEmpty()) System.out.println("Nu există rezultate.");
                            else listaVideografi.forEach(System.out::println);
                            break;
                        case 2:
                            int exp2 = citesteOptiune(scanner, "Introduceți experiența care doriți: ");

                            List<Angajat> listaVideografiExp = dao.afisareDupaFunctieSiExperientaUser("videograf", exp2);
                            if (listaVideografiExp.isEmpty()) System.out.println("Nu există rezultate.");
                            else listaVideografiExp.forEach(System.out::println);
                            break;
                        default:
                            System.out.print("Opțiune invalidă. Introduceți una dintre cele 2 posibile.");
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