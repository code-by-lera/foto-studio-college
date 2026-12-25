package fotostudio.model;

import fotostudio.enumerari.*;

import java.time.LocalDate;

public class TipStudio extends Inregistrare {
    private Angajat specialist;
    private TipSala sala;
    private int oreDeLucru;
    private String editate;

    public TipStudio(int idInregistrare, Client client, LocalDate dataProgramare, double pretFinal,
                     TipInregistrare tip, Angajat specialist, TipSala sala, int oreDeLucru, String editate) {

        super(idInregistrare, client, dataProgramare, pretFinal, tip);
        this.specialist = specialist;
        this.sala = sala;
        this.oreDeLucru = oreDeLucru;
        this.editate = editate;
    }

    public Angajat getSpecialist() { return specialist; }
    public void setSpecialist(Angajat specialist) { this.specialist = specialist;}

    public TipSala getSala() { return sala; }
    public void setSala(TipSala sala) { this.sala = sala; }

    public int getOreDeLucru() { return oreDeLucru; }
    public void setOreDeLucru(int oreDeLucru) { this.oreDeLucru = oreDeLucru; }

    public String getEditate() { return editate; }
    public void setEditate(String editate) { this.editate = editate; }

    public String getDetaliiSpecifice() {
        return "Sala: " + sala + "\nFotograf: " + specialist.getNumeCompletAngajat() + "\nOre de filmare: " + oreDeLucru + "\nEditate: " + editate;
    }
}
