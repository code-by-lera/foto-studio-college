package fotostudio.meniu;

import fotostudio.enumerari.*;
import fotostudio.model.*;
import fotostudio.repository.*;
import fotostudio.servicii.CalcularePretService;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import static fotostudio.servicii.InregistrareService.*;
import static fotostudio.servicii.ValidationService.*;

public class InregistrareMenu {
    Scanner scanner = new Scanner(System.in);
    InregistrareDAO dao = new InregistrareDAO();
    ClientDAO clientDAO = new ClientDAO();
    AngajatDAO angajatDAO = new AngajatDAO();
    EvenimentDAO evenimentDAO = new EvenimentDAO();
    StudioDAO studioDAO = new StudioDAO();
    ExteriorDAO exteriorDAO = new ExteriorDAO();


    public void infoInregistrari(){
        boolean running = true;

        while (running) {
            System.out.println("1. Afișarea tuturor înregistrărilor");
            System.out.println("2. Adăugarea unei noi înregistrări");
            System.out.println("3. Modificarea unei înregistrări");
            System.out.println("4. Ștergerea unei înregistrări după id");
            System.out.println("5. Filtrarea înregistrărilor după criterii");
            System.out.println("0. Revenire la Admin Menu");

            int optiune1 = citesteOptiune(scanner, "Opțiunea: ");

            switch (optiune1) {
                case 1:
                    System.out.println("Pentru ce perioadă?");
                    System.out.println("→ astăzi(1)");
                    System.out.println("→ săptămâna curentă(2)");
                    System.out.println("→ luna curentă(3)");
                    System.out.println("→ dată specifică(4)");
                    System.out.println("→ interval specific(5)");

                    int optiune2 = citesteOptiune(scanner, "Opțiunea: ");

                    switch(optiune2){
                        case 1:
                            LocalDate azi = LocalDate.now();
                            afiseazaLista(dao.getByInterval(azi, azi));
                            break;
                        case 2:
                            LocalDate startSaptamana = LocalDate.now().with(DayOfWeek.MONDAY);
                            LocalDate endSaptamana = startSaptamana.plusDays(6);
                            afiseazaLista(dao.getByInterval(startSaptamana, endSaptamana));
                            break;
                        case 3:
                            LocalDate startLuna = LocalDate.now().withDayOfMonth(1);
                            LocalDate endLuna = startLuna.plusMonths(1).minusDays(1);
                            afiseazaLista(dao.getByInterval(startLuna, endLuna));
                            break;
                        case 4:
                            System.out.println("ATENȚIE! Respectați formatul (yyyy-mm-dd)");
                            LocalDate data = citesteData(scanner, "Data: ");
                            afiseazaLista(dao.getByInterval(data, data));
                            break;
                        case 5:
                            System.out.println("ATENȚIE! Respectați formatul (yyyy-mm-dd)");
                            LocalDate start = citesteData(scanner, "Data început:");
                            LocalDate end = citesteData(scanner, "Data sfârșit: ");
                            afiseazaLista(dao.getByInterval(start, end));
                            break;
                    }
                    break;
                case 2:
                    System.out.println("[Verificare dacă clientul deja există]");
                    String telefon = citesteTelefonValid(scanner, "Telefon client: ");

                    Client client = clientDAO.gasireDupaTelefon(telefon);

                    if (client == null) {
                        System.out.println("Adaugarea clientului nou!");
                        String nume = citesteNumeValid(scanner, "Nume: ");
                        String prenume = citesteNumeValid(scanner, "Prenume: ");
                        String email = citesteGmailValid(scanner, "Email: ");
                        TipPersoana tipPersoana;
                        while (true) {
                            System.out.print("Tip (FIZICA/JURIDICA): ");
                            try {
                                tipPersoana = TipPersoana.valueOf(scanner.nextLine().trim().toUpperCase());
                                break;
                            } catch (IllegalArgumentException e) {
                                System.out.println("Tip invalid! Introduceți exact fizica sau juridica.");
                            }
                        }
                        client = new Client(nume, prenume, telefon, email, tipPersoana);
                        int idClient = clientDAO.adaugareNoua(client);

                        if (idClient == -1) {
                            System.out.println("Eroare la salvarea clientului!");
                            return;
                        }
                        client.setIdClient(idClient);
                    }

                    System.out.println("ATENȚIE! Respectați formatul (yyyy-mm-dd)");
                    LocalDate data;
                    while (true) {
                        data = citesteData(scanner, "Data programare: ");
                        if (data.isBefore(LocalDate.now())) {
                            System.out.println("Eroare: Data nu poate fi în trecut!");
                        } else { break; }
                    }

                    System.out.println("Alegeți tipul de înregistrare:");
                    System.out.println("→ Eveniment(1)");
                    System.out.println("→ Studio(2)");
                    System.out.println("→ Exterior(3)");

                    int tip = citesteOptiune(scanner, "Opțiunea: ");

                    switch (tip) {
                        case 1 -> { //EVENIMENT
                            EvenimentDenumire denumire = null;
                            TipServiciu serviciu = null;
                            Angajat fotograf = null;
                            Angajat videograf = null;

                            while (denumire == null) {
                                System.out.println("Alegeți tipul de eveniment: ");
                                System.out.println("→ Nunta(1)");
                                System.out.println("→ Cumetrie(2)");
                                System.out.println("→ Corporate(3)");
                                System.out.println("→ Banchet(4)");

                                int tipEv = citesteOptiune(scanner, "Opțiunea: ");

                                switch (tipEv) {
                                    case 1 -> denumire = EvenimentDenumire.NUNTA;
                                    case 2 -> denumire = EvenimentDenumire.CUMETRIE;
                                    case 3 -> denumire = EvenimentDenumire.CORPORATE;
                                    case 4 -> denumire = EvenimentDenumire.BANCHET;
                                    default -> System.out.println("Opțiune invalidă. Alegeți dintre cele propuse.");
                                }
                            }

                            while (serviciu == null) {
                                System.out.println("Alegeți tipul de serviciu:");
                                System.out.println("→ doar fotograf(1)");
                                System.out.println("→ doar videograf(2)");
                                System.out.println("→ fotograf și videogarf(3)");

                                int tipSev = citesteOptiune(scanner, "Opțiunea: ");

                                switch (tipSev) {
                                    case 1 -> serviciu = TipServiciu.FOTOGRAF;
                                    case 2 -> serviciu = TipServiciu.VIDEOGRAF;
                                    case 3 -> serviciu = TipServiciu.PACHET;
                                    default -> System.out.println("Opțiune invalidă. Alegeți dintre cele propuse.");
                                }
                            }

                            if (serviciu == TipServiciu.FOTOGRAF) {
                                fotograf = alegeAngajatSpecific(scanner, iduriFotografi, "fotograf", angajatDAO.getFotografi(), angajatDAO.getRandomFotograf());
                            }

                            else if (serviciu == TipServiciu.VIDEOGRAF) {
                                videograf = alegeAngajatSpecific(scanner, iduriVideografi, "videograf", angajatDAO.getVideografi(), angajatDAO.getRandomVideograf());
                            }

                            else if (serviciu == TipServiciu.PACHET) {
                                fotograf = alegeAngajatSpecific(scanner, iduriFotografi, "fotograf", angajatDAO.getFotografi(), angajatDAO.getRandomFotograf());
                                System.out.println();
                                videograf = alegeAngajatSpecific(scanner, iduriVideografi, "videograf", angajatDAO.getVideografi(), angajatDAO.getRandomVideograf());
                            }

                            scanner.nextLine();
                            Adresa adresa = citesteAdresaValida(scanner);

                            int ore = citesteOre(scanner);

                            TipEveniment ev = new TipEveniment(
                                    0,
                                    client,
                                    data,
                                    0,
                                    TipInregistrare.EVENIMENT,
                                    denumire,
                                    serviciu,
                                    adresa,
                                    ore,
                                    fotograf,
                                    videograf
                            );
                            double pret = CalcularePretService.calcularePretEveniment(
                                    denumire,
                                    ore,
                                    client,
                                    fotograf,
                                    videograf
                            );
                            ev.setPretFinal(pret);
                            evenimentDAO.adaugaEveniment(ev);
                        }
                        case 2 -> { //STUDIO
                            TipSala sala = null;
                            Angajat fotograf = null;

                            while (sala == null) {
                                System.out.println("Alegeți tipul de sala:");
                                System.out.println("→ decorata sezon(1)");
                                System.out.println("→ decorata personalizat(2)");
                                System.out.println("→ simpla/curata/alba(3)");

                                int opt = citesteOptiune(scanner, "Opțiunea: ");

                                switch (opt) {
                                    case 1 -> sala = TipSala.SALA1;
                                    case 2 -> sala = TipSala.SALA2;
                                    case 3 -> sala = TipSala.SALA3;
                                    default -> System.out.println("Opțiune invalidă. Alegeți dintre cele propuse.");
                                }
                            }

                            fotograf = alegeAngajatSpecific(scanner, iduriFotografi, "fotograf", angajatDAO.getFotografi(), angajatDAO.getRandomFotograf());

                            String editare = citesteEditare(scanner);

                            int ore = citesteOre(scanner);

                            TipStudio st = new TipStudio(
                                    0,
                                    client,
                                    data,
                                    0,
                                    TipInregistrare.STUDIO,
                                    fotograf,
                                    sala,
                                    ore,
                                    editare
                            );
                            double pret = CalcularePretService.calcularePretStudio(
                                    sala,
                                    ore,
                                    editare,
                                    client,
                                    fotograf
                            );
                            st.setPretFinal(pret);
                            studioDAO.adaugaStudio(st);
                        }
                        case 3 -> { //EXTERIOR
                            Angajat fotograf = null;

                            String editare = citesteEditare(scanner);

                            int ore = citesteOre(scanner);

                            Adresa adresa = citesteAdresaValida(scanner);

                            fotograf = alegeAngajatSpecific(scanner, iduriFotografi, "fotograf", angajatDAO.getFotografi(), angajatDAO.getRandomFotograf());


                            TipExterior ex = new TipExterior(
                                    0,
                                    client,
                                    data,
                                    0,
                                    TipInregistrare.EXTERIOR,
                                    adresa,
                                    ore,
                                    editare,
                                    fotograf
                            );
                            double pret = CalcularePretService.calcularePretExterior(
                                    ore,
                                    editare,
                                    client,
                                    fotograf
                            );
                            ex.setPretFinal(pret);
                            exteriorDAO.adaugaExterior(ex);
                        }
                    }
                    break;
                case 3: //Modificarea unei inregistrari
                    int id = citesteOptiune(scanner, "Introduceți ID înregistrare: ");

                    Inregistrare inregistrare = dao.gasireDupaId(id);

                    if (inregistrare == null) {
                        System.out.println("Înregistrarea dată nu există!");
                        return;
                    }

                    if (!dao.esteInViitor(id)) {
                        System.out.println("Nu puteți modifica o înregistrare din trecut!");
                        return;
                    }

                    TipInregistrare tip2 = dao.getTipInregistrare(id);

                    switch (tip2) {
                        case EVENIMENT -> {
                            TipEveniment ev = evenimentDAO.gasireDupaId(id);

                            System.out.println("Ce doriți să modificați?");
                            System.out.println("1. Orele de filmare");
                            System.out.println("2. Adresa evenimentului");
                            System.out.println("3. Tip eveniment");

                            int op = citesteOptiune(scanner, "Opțiunea: ");

                            switch (op) {
                                case 1 -> {
                                    int ore = citesteOre(scanner);
                                    ev.setOreDeLucru(ore);
                                }
                                case 2 -> {
                                    System.out.print("Introduceți adresa schimbată ");
                                    Adresa adresa = citesteAdresaValida(scanner);
                                    ev.setAdresa(adresa);
                                }
                                case 3 -> {
                                    System.out.println("La ce eveniment schimbați înregistrarea?:");
                                    System.out.println("1. NUNTA");
                                    System.out.println("2. CUMETRIE");
                                    System.out.println("3. CORPORATE");
                                    System.out.println("4. BANCHET");

                                    int alegere = citesteOptiune(scanner, "Opțiunea: ");

                                    switch (alegere) {
                                        case 1 -> ev.setDenumire(EvenimentDenumire.NUNTA);
                                        case 2 -> ev.setDenumire(EvenimentDenumire.CUMETRIE);
                                        case 3 -> ev.setDenumire(EvenimentDenumire.CORPORATE);
                                        case 4 -> ev.setDenumire(EvenimentDenumire.BANCHET);
                                    }
                                }
                            }

                            double pretNou = CalcularePretService.calcularePretEveniment(
                                    ev.getDenumire(),
                                    ev.getOreDeLucru(),
                                    ev.getClient(),
                                    ev.getFotograf(),
                                    ev.getVideograf()
                            );

                            ev.setPretFinal(pretNou);

                            evenimentDAO.modificareEveniment(id, ev);
                            dao.updatePret(id, pretNou);
                            System.out.println("Eveniment modificat!");
                        }
                        case STUDIO -> {
                            TipStudio st = studioDAO.gasireDupaId(id);
                            System.out.println("Ce doriți să modificați?");
                            System.out.println("1. Orele de filmare");
                            System.out.println("2. Editarea fotografiilor");

                            int op = citesteOptiune(scanner, "Opțiunea: ");

                            switch (op) {
                                case 1 -> {
                                    int ore = citesteOre(scanner);
                                    st.setOreDeLucru(ore);
                                }
                                case 2 -> {
                                    String editare = citesteEditare(scanner);
                                    st.setEditate(editare);
                                }
                            }

                            double pretNou = CalcularePretService.calcularePretStudio(
                                    st.getSala(),
                                    st.getOreDeLucru(),
                                    st.getEditate(),
                                    st.getClient(),
                                    st.getSpecialist()
                            );
                            st.setPretFinal(pretNou);
                            studioDAO.modificareStudio(id, st);
                            dao.updatePret(id, pretNou);
                            System.out.println("Studio modificat!");
                        }
                        case EXTERIOR -> {
                            TipExterior ex = exteriorDAO.gasireDupaId(id);
                            System.out.println("Ce doriți să modificați?");
                            System.out.println("1. Orele de filmare");
                            System.out.println("2. Adresa de filmare");
                            System.out.println("3. Editarea fotografiilor");

                            int op = citesteOptiune(scanner, "Opțiunea: ");

                            switch (op) {
                                case 1 -> {
                                    int ore = citesteOre(scanner);
                                    ex.setOreDeLucru(ore);
                                }
                                case 2 -> {
                                    System.out.print("Introduceți adresa schimbată ");
                                    Adresa adresa = citesteAdresaValida(scanner);
                                    ex.setAdresa(adresa);
                                }
                                case 3 -> {
                                    String editare = citesteEditare(scanner);
                                    ex.setEditate(editare);
                                }
                            }

                            double pretNou = CalcularePretService.calcularePretExterior(
                                    ex.getOreDeLucru(),
                                    ex.getEditate(),
                                    ex.getClient(),
                                    ex.getSpecialist()
                            );

                            ex.setPretFinal(pretNou);
                            exteriorDAO.modificareExterior(id, ex);
                            dao.updatePret(id, pretNou);
                            System.out.println("Exterior modificat!");
                        }
                    }
                  break;
                case 4:
                    int id3 = citesteOptiune(scanner, "Introduceți id-ul spre ștergere: ");

                    Inregistrare inregistrare2 = dao.gasireDupaId(id3);

                    if (inregistrare2 == null) {
                        System.out.println("Înregistrarea nu există!");
                        return;
                    }

                    if (!dao.esteInViitor(id3)) {
                        System.out.println("Nu puteți modifica o înregistrare din trecut!");
                        return;
                    }

                    TipInregistrare tip3 = dao.getTipInregistrare(id3);

                    switch (tip3) {
                        case EVENIMENT -> evenimentDAO.stergeEveniment(id3);
                        case STUDIO -> studioDAO.stergeStudio(id3);
                        case EXTERIOR ->exteriorDAO.stergeExterior(id3);
                    }

                    dao.stergeInregistrare(id3);
                    System.out.println("Înregistrarea a fost ștearsă!");
                    break;
                case 5:
                    System.out.println("După care criteriu doriți filtrarea?");
                    System.out.println("→ după tipul înregistrării(1)");
                    System.out.println("→ după tipul clientului(2)");

                    int op5 = citesteOptiune(scanner, "Opțiunea: ");

                    switch (op5) {
                        case 1 -> {
                            System.out.println("→ eveniment(1)");
                            System.out.println("→ studio(2)");
                            System.out.println("→ exterior(2)");

                            int op6 = citesteOptiune(scanner, "Opțiunea: ");

                            switch (op6) {
                                case 1 -> { //eveniment
                                    System.out.println("Pentru ce perioadă filtrarea?");
                                    System.out.println("→ luna curentă(1)");
                                    System.out.println("→ interval specific(2)");

                                    int op7 = citesteOptiune(scanner, "Opțiunea: ");

                                    switch(op7) {
                                        case 1:
                                            LocalDate startSaptamana = LocalDate.now().with(DayOfWeek.MONDAY);
                                            LocalDate endSaptamana = startSaptamana.plusDays(6);
                                            List<Inregistrare> lista = dao.getByInterval(startSaptamana, endSaptamana);

                                            for (Inregistrare i : lista) {
                                                if (i.getTip() == TipInregistrare.EVENIMENT) {
                                                    System.out.println(i);
                                                }
                                            }
                                            break;
                                        case 2:
                                            System.out.print("ATENȚIE! Respectați formatul (yyyy-mm-dd)");
                                            LocalDate start = citesteData(scanner, "Data început:");
                                            LocalDate end = citesteData(scanner, "Data sfârșit: ");
                                            List<Inregistrare> lista2 = dao.getByInterval(start, end);

                                            for (Inregistrare i : lista2) {
                                                if (i.getTip() == TipInregistrare.EVENIMENT) {
                                                    System.out.println(i);
                                                }
                                            }
                                            break;
                                        default : System.out.println("Opțiune invalidă.");
                                    }
                                }
                                case 2 -> { //studio
                                    System.out.println("Pentru ce perioadă filtrarea?");
                                    System.out.println("→ luna curentă(1)");
                                    System.out.println("→ interval specific(2)");

                                    int op8 = citesteOptiune(scanner, "Opțiunea: ");

                                    switch(op8) {
                                        case 1:
                                            LocalDate startSaptamana = LocalDate.now().with(DayOfWeek.MONDAY);
                                            LocalDate endSaptamana = startSaptamana.plusDays(6);
                                            List<Inregistrare> lista = dao.getByInterval(startSaptamana, endSaptamana);

                                            for (Inregistrare i : lista) {
                                                if (i.getTip() == TipInregistrare.STUDIO) {
                                                    System.out.println(i);
                                                }
                                            }
                                            break;
                                        case 2:
                                            System.out.print("ATENȚIE! Respectați formatul (yyyy-mm-dd)");
                                            LocalDate start = citesteData(scanner, "Data început:");
                                            LocalDate end = citesteData(scanner, "Data sfârșit: ");
                                            List<Inregistrare> lista2 = dao.getByInterval(start, end);

                                            for (Inregistrare i : lista2) {
                                                if (i.getTip() == TipInregistrare.STUDIO) {
                                                    System.out.println(i);
                                                }
                                            }
                                            break;
                                        default : System.out.println("Opțiune invalidă.");
                                    }
                                }
                                case 3 -> { //exterior
                                    System.out.println("Pentru ce perioadă filtrarea?");
                                    System.out.println("→ luna curentă(1)");
                                    System.out.println("→ interval specific(2)");

                                    int op9 = citesteOptiune(scanner, "Opțiunea: ");

                                    switch(op9) {
                                        case 1:
                                            LocalDate startSaptamana = LocalDate.now().with(DayOfWeek.MONDAY);
                                            LocalDate endSaptamana = startSaptamana.plusDays(6);
                                            List<Inregistrare> lista = dao.getByInterval(startSaptamana, endSaptamana);

                                            for (Inregistrare i : lista) {
                                                if (i.getTip() == TipInregistrare.EXTERIOR) {
                                                    System.out.println(i);
                                                }
                                            }
                                            break;
                                        case 2:
                                            System.out.print("ATENȚIE! Respectați formatul (yyyy-mm-dd)");
                                            LocalDate start = citesteData(scanner, "Data început:");
                                            LocalDate end = citesteData(scanner, "Data sfârșit: ");
                                            List<Inregistrare> lista2 = dao.getByInterval(start, end);

                                            for (Inregistrare i : lista2) {
                                                if (i.getTip() == TipInregistrare.EXTERIOR) {
                                                    System.out.println(i);
                                                }
                                            }
                                            break;
                                        default : System.out.println("Opțiune invalidă.");
                                    }
                                }
                            }

                        }
                        case 2 -> {
                            System.out.println("→ persoană fizică(1)");
                            System.out.println("→ persoană juridică(2)");

                            int op10 = citesteOptiune(scanner, "Opțiunea: ");

                            switch (op10) {
                                case 1 -> { //fizica
                                    System.out.println("Pentru ce perioadă filtrarea?");
                                    System.out.println("→ luna curentă(1)");
                                    System.out.println("→ interval specific(2)");

                                    int op11 = citesteOptiune(scanner, "Opțiunea: ");

                                    switch(op11) {
                                        case 1:
                                            LocalDate startSaptamana = LocalDate.now().with(DayOfWeek.MONDAY);
                                            LocalDate endSaptamana = startSaptamana.plusDays(6);
                                            List<Inregistrare> lista = dao.getByInterval(startSaptamana, endSaptamana);

                                            for (Inregistrare i : lista) {
                                                if (i.getClient().getTipPers() == TipPersoana.FIZICA) {
                                                    System.out.println(i);
                                                }
                                            }
                                            break;
                                        case 2:
                                            System.out.print("ATENȚIE! Respectați formatul (yyyy-mm-dd)");
                                            LocalDate start = citesteData(scanner, "Data început:");
                                            LocalDate end = citesteData(scanner, "Data sfârșit: ");
                                            List<Inregistrare> lista2 = dao.getByInterval(start, end);

                                            for (Inregistrare i : lista2) {
                                                if (i.getClient().getTipPers() == TipPersoana.FIZICA) {
                                                    System.out.println(i);
                                                }
                                            }
                                            break;
                                        default : System.out.println("Opțiune invalidă.");
                                    }
                                }
                                case 2 -> { //juridica
                                    System.out.println("Pentru ce perioadă filtrarea?");
                                    System.out.println("→ luna curentă(1)");
                                    System.out.println("→ interval specific(2)");

                                    int op12 = citesteOptiune(scanner, "Opțiunea: ");

                                    switch(op12) {
                                        case 1:
                                            LocalDate startSaptamana = LocalDate.now().with(DayOfWeek.MONDAY);
                                            LocalDate endSaptamana = startSaptamana.plusDays(6);
                                            List<Inregistrare> lista = dao.getByInterval(startSaptamana, endSaptamana);

                                            for (Inregistrare i : lista) {
                                                if (i.getClient().getTipPers() == TipPersoana.JURIDICA) {
                                                    System.out.println(i);
                                                }
                                            }
                                            break;
                                        case 2:
                                            System.out.print("ATENȚIE! Respectați formatul (yyyy-mm-dd)");
                                            LocalDate start = citesteData(scanner, "Data început:");
                                            LocalDate end = citesteData(scanner, "Data sfârșit: ");
                                            List<Inregistrare> lista2 = dao.getByInterval(start, end);

                                            for (Inregistrare i : lista2) {
                                                if (i.getClient().getTipPers() == TipPersoana.JURIDICA) {
                                                    System.out.println(i);
                                                }
                                            }
                                            break;
                                        default : System.out.println("Opțiune invalidă.");
                                    }
                                }
                            }
                        }
                    }
                    break;
                case 0:
                    running = false;
                    break;
                default : System.out.println("Opțiune invalidă.");
            }
        }
    }
    public void infoInregistrariUser(){
        boolean running5 = true;

        while (running5) {
            System.out.println("Serviciile propuse de FOTO STUDIO sunt diverse!"
                    + "\nPuteți simula și estima prețul final pentru înregistrarea dorită!");
            System.out.println("Compania propune trei tipuri de servicii esențiale. "
                    + "\nFilmări la evenimente speciale, în studio și în aer liber. ");

            System.out.println("Ce tip de client sunteți:");
            System.out.println("→ Persoană fizică(1)");
            System.out.println("→ Persoană juridică(2)");

            TipPersoana persoana = null;
            int pers = citesteOptiune(scanner, "Opțiunea: ");

            switch (pers) {
                case 1 -> persoana = TipPersoana.FIZICA;
                case 2 -> persoana = TipPersoana.JURIDICA;
                default -> System.out.println("Optiune invalidă.");
            }

            System.out.println("Alegeți tipul de serviciu dorit:");
            System.out.println("→ Filmare la eveniment(1)");
            System.out.println("→ Filmare în studio(2)");
            System.out.println("→ Filmare în exterior(3)");

            int tip = citesteOptiune(scanner, "Opțiunea: ");

            switch (tip) {
                case 1 -> { //EVENIMENT
                    EvenimentDenumire denumire = null;
                    TipServiciu serviciu = null;
                    Angajat fotograf = null;
                    Angajat videograf = null;

                    while (denumire == null) {
                        System.out.print("Alegeți tipul de eveniment: ");
                        System.out.println("→ Nunta(1)");
                        System.out.println("→ Cumetrie(2)");
                        System.out.println("→ Corporate(3)");
                        System.out.println("→ Banchet(4)");

                        int tipEv = citesteOptiune(scanner, "Opțiunea: ");

                        switch (tipEv) {
                            case 1 -> denumire = EvenimentDenumire.NUNTA;
                            case 2 -> denumire = EvenimentDenumire.CUMETRIE;
                            case 3 -> denumire = EvenimentDenumire.CORPORATE;
                            case 4 -> denumire = EvenimentDenumire.BANCHET;
                            default -> System.out.println("Opțiune invalidă. Alegeți dintre cele propuse.");
                        }
                    }

                    while (serviciu == null) {
                        System.out.println("Alegeți pachetul de serviciu:");
                        System.out.println("→ doar fotograf(1)");
                        System.out.println("→ doar videograf(2)");
                        System.out.println("→ fotograf și videogarf(3)");

                        int tipSev = citesteOptiune(scanner, "Opțiunea: ");

                        switch (tipSev) {
                            case 1 -> serviciu = TipServiciu.FOTOGRAF;
                            case 2 -> serviciu = TipServiciu.VIDEOGRAF;
                            case 3 -> serviciu = TipServiciu.PACHET;
                            default -> System.out.println("Opțiune invalidă. Alegeți dintre cele propuse.");
                        }
                    }
                    if (serviciu == TipServiciu.FOTOGRAF) {
                        fotograf = alegeAngajatSpecific(scanner, iduriFotografi, "fotograf", angajatDAO.getFotografi(), angajatDAO.getRandomFotograf());
                    }

                    else if (serviciu == TipServiciu.VIDEOGRAF) {
                        videograf = alegeAngajatSpecific(scanner, iduriVideografi, "videograf", angajatDAO.getVideografi(), angajatDAO.getRandomVideograf());
                    }

                    else if (serviciu == TipServiciu.PACHET) {
                        fotograf = alegeAngajatSpecific(scanner, iduriFotografi, "fotograf", angajatDAO.getFotografi(), angajatDAO.getRandomFotograf());
                        System.out.println();
                        videograf = alegeAngajatSpecific(scanner, iduriVideografi, "videograf", angajatDAO.getVideografi(), angajatDAO.getRandomVideograf());
                    }
                    scanner.nextLine();

                    int ore = citesteOre(scanner);

                    double pret = CalcularePretService.pretEvenimentUser(denumire, ore, persoana, fotograf, videograf);
                    System.out.println("Prețul estimat înregistrării dumneavoastră este de " + pret + " lei.");                }
                case 2 -> { //STUDIO
                    TipSala sala = null;
                    Angajat fotograf = null;

                    while (sala == null) {
                        System.out.println("Alegeți tipul de sala:");
                        System.out.println("→ decorata sezon(1)");
                        System.out.println("→ decorata personalizat(2)");
                        System.out.println("→ simpla/curata/alba(3)");

                        int opt = scanner.nextInt();

                        switch (opt) {
                            case 1 -> sala = TipSala.SALA1;
                            case 2 -> sala = TipSala.SALA2;
                            case 3 -> sala = TipSala.SALA3;
                            default -> System.out.println("Opțiune invalidă. Alegeți dintre cele propuse.");
                        }
                    }

                    fotograf = alegeAngajatSpecific(scanner, iduriFotografi, "fotograf", angajatDAO.getFotografi(), angajatDAO.getRandomFotograf());

                    String editare = citesteEditare(scanner);

                    int ore = citesteOre(scanner);

                    double pret = CalcularePretService.pretStudioUser(sala, ore, editare, persoana, fotograf);
                    System.out.println("Prețul estimat înregistrării dumneavoastră este de " + pret + " lei.");
                }
                case 3 -> { //EXTERIOR
                    Angajat fotograf = null;
                    fotograf = alegeAngajatSpecific(scanner, iduriFotografi, "fotograf", angajatDAO.getFotografi(), angajatDAO.getRandomFotograf());

                    String editare = citesteEditare(scanner);

                    int ore = citesteOre(scanner);

                    double pret = CalcularePretService.pretExteriorUser(ore, editare, persoana, fotograf);
                    System.out.println("Prețul estimat înregistrării dumneavoastră este de " + pret + " lei.");
                }
            }
            break;
        }
    }

    public static void afiseazaLista(List<Inregistrare> lista) {
        if (lista == null || lista.isEmpty()) {
            System.out.println("Nu există înregistrări.");
            return;
        }
        for (Inregistrare i : lista) {
            System.out.println(i);
            System.out.println("------------------------");
        }
    }

    List<Integer> iduriFotografi = List.of(1, 2, 4, 5, 7, 8, 10, 11, 13, 16, 19, 22);
    List<Integer> iduriVideografi = List.of(3, 6, 9, 12, 14, 15, 17, 18, 20, 21);
}
