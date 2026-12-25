package fotostudio.servicii;

import fotostudio.enumerari.EvenimentDenumire;
import fotostudio.enumerari.TipPersoana;
import fotostudio.enumerari.TipSala;
import fotostudio.model.Angajat;
import fotostudio.model.Client;

public class CalcularePretService {

    public static double calcularePretStudio(TipSala sala, int ore, String editare, Client client, Angajat fotograf) {
        double pret = 0;

        switch (sala) {
            case SALA1:
                pret += 300 * ore;
                break;
            case SALA2:
                pret += 895;
                break;
            case SALA3:
                pret += 200 * ore;
                break;
        }

        double tarifFotograf = 350 + (fotograf.getExperienta() * 50);
        pret += tarifFotograf * ore;

        if (editare.equalsIgnoreCase("da")) { pret += 200; }

        if (client.getTipPers() == TipPersoana.FIZICA) { pret += pret * 0.06;
        } else { pret += pret * 0.04;}

        return pret;
    }

    public static double calcularePretEveniment(EvenimentDenumire tipEveniment, int ore, Client client, Angajat fotograf, Angajat videograf) {
        double pret = 0;
        double baza = 1000;

        switch (tipEveniment) {
            case NUNTA:
                baza += baza * 0.25;
                break;
            case CUMETRIE:
                baza += baza * 0.20;
                break;
            case CORPORATE:
                baza += baza * 0.20;
                break;
            case BANCHET:
                baza += baza * 0.18;
                break;
        }

        pret += baza;

        if (fotograf != null) { pret += (350 + fotograf.getExperienta() * 50) * ore; }
        if (videograf != null) { pret += (350 + videograf.getExperienta() * 50) * ore; }

        if (client.getTipPers() == TipPersoana.FIZICA) { pret += pret * 0.06;
        } else { pret += pret * 0.04; }

        return pret;
    }

    public static double calcularePretExterior(int ore, String editare, Client client, Angajat fotograf) {
        double pret = 0;

        double tarif = 350 + fotograf.getExperienta() * 50;

        pret += tarif * ore;
        pret += pret * 0.09;

        if (editare.equalsIgnoreCase("da")) { pret += 200; }

        if (client.getTipPers() == TipPersoana.FIZICA) { pret += pret * 0.06;
        } else { pret += pret * 0.04; }

        return pret;
    }

    public static double pretEvenimentUser(EvenimentDenumire tipEveniment, int ore, TipPersoana tipPersoana, Angajat fotograf, Angajat videograf) {

        double pret = 0;
        double baza = 1000;

        switch (tipEveniment) {
            case NUNTA:
                baza += baza * 0.25;
                break;

            case CUMETRIE:
                baza += baza * 0.20;
                break;

            case CORPORATE:
                baza += baza * 0.20;
                break;

            case BANCHET:
                baza += baza * 0.18;
                break;
        }

        pret += baza;

        if (fotograf != null) {
            pret += (350 + fotograf.getExperienta() * 50) * ore;
        }

        if (videograf != null) {
            pret += (350 + videograf.getExperienta() * 50) * ore;
        }

        if (tipPersoana == TipPersoana.FIZICA) {
            pret += pret * 0.06;
        } else {
            pret += pret * 0.04;
        }

        return pret;
    }

    public static double pretStudioUser(TipSala sala, int ore, String editare, TipPersoana tipPersoana, Angajat fotograf) {
        double pret = 0;

        switch (sala) {
            case SALA1:
                pret += 300 * ore;
                break;

            case SALA2:
                pret += 895;
                break;

            case SALA3:
                pret += 200 * ore;
                break;
        }

        double tarifFotograf = 350 + (fotograf.getExperienta() * 50);
        pret += tarifFotograf * ore;

        if (editare.equalsIgnoreCase("da")) {
            pret += 200;
        }

        if (tipPersoana == TipPersoana.FIZICA) {
            pret += pret * 0.06;
        } else {
            pret += pret * 0.04;
        }
        return pret;
    }

    public static double pretExteriorUser(int ore, String editare, TipPersoana tipPersoana, Angajat fotograf) {
        double pret = 0;

        double tarif = 350 + fotograf.getExperienta() * 50;

        pret += tarif * ore;
        pret += pret * 0.09;

        if (editare.equalsIgnoreCase("da")) {
            pret += 200;
        }

        if (tipPersoana == TipPersoana.FIZICA) {
            pret += pret * 0.06;
        } else {
            pret += pret * 0.04;
        }

        return pret;
    }
}
