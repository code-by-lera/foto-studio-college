package fotostudio.model;

import fotostudio.enumerari.TipInregistrare;

import java.time.LocalDate;

public class TipExterior extends Inregistrare{
    private Adresa adresa;
    private int oreDeLucru;
    private String editate;
    private Angajat specialist;

    public TipExterior(int idInregistrare, Client client, LocalDate dataProgramare, double pretFinal,
                       TipInregistrare tip, Adresa adresa, int oreDeLucru, String editate, Angajat specialist) {

        super(idInregistrare, client, dataProgramare, pretFinal, tip);
        this.adresa = adresa;
        this.oreDeLucru = oreDeLucru;
        this.editate = editate;
        this.specialist =specialist;
    }

    public Adresa getAdresa() { return adresa; }
    public void setAdresa(Adresa adresa) { this.adresa = adresa; }

    public int getOreDeLucru() { return oreDeLucru; }
    public void setOreDeLucru(int oreDeLucru) { this.oreDeLucru = oreDeLucru; }

    public String getEditate() { return editate; }
    public void setEditate(String editate) { this.editate = editate; }

    public Angajat getSpecialist() { return specialist; }
    public void setSpecialist(Angajat specialist) { this.specialist = specialist; }

    public String getDetaliiSpecifice() {
        return "Adresa: " + adresa + "\nOre de filmare: " + oreDeLucru + "\nEditate: " + editate;
    }
}
