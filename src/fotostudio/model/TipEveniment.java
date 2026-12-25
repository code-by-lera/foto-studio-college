package fotostudio.model;

import fotostudio.enumerari.EvenimentDenumire;
import fotostudio.enumerari.TipInregistrare;
import fotostudio.enumerari.TipServiciu;

import java.time.LocalDate;

public class TipEveniment extends Inregistrare {
    private EvenimentDenumire denumire;
    private TipServiciu serviciu;
    private Adresa adresa;
    private int oreDeLucru;
    private Angajat fotograf;
    private Angajat videograf;

    public TipEveniment(int idInregistrare, Client client, LocalDate dataProgramare, double pretFinal, TipInregistrare tip, EvenimentDenumire denumire,
                        TipServiciu serviciu, Adresa adresa, int oreDeLucru, Angajat fotograf, Angajat videograf) {

        super(idInregistrare, client, dataProgramare, pretFinal, tip);
        this.denumire = denumire;
        this.serviciu = serviciu;
        this.adresa = adresa;
        this.oreDeLucru = oreDeLucru;
        this.fotograf = fotograf;
        this.videograf = videograf;
    }

    public TipEveniment(int idInregistrare, Client client, LocalDate dataProgramare, double pretFinal, TipInregistrare tip, EvenimentDenumire denumire,
                        Adresa adresa, int oreDeLucru, Angajat fotograf, Angajat videograf) {

        super(idInregistrare, client, dataProgramare, pretFinal, tip);
        this.denumire = denumire;
        this.adresa = adresa;
        this.oreDeLucru = oreDeLucru;
        this.fotograf = fotograf;
        this.videograf = videograf;
    }

    public EvenimentDenumire getDenumire() { return denumire; }
    public void setDenumire(EvenimentDenumire denumire) { this.denumire = denumire; }

    public TipServiciu getServiciu() { return serviciu; }
    public void setServiciu(TipServiciu serviciu) { this.serviciu = serviciu; }

    public Adresa getAdresa() { return adresa; }
    public void setAdresa(Adresa adresa) { this.adresa = adresa; }

    public int getOreDeLucru() { return oreDeLucru; }
    public void setOreDeLucru(int oreDeLucru) { this.oreDeLucru = oreDeLucru; }

    public Angajat getFotograf() { return fotograf; }
    public void setFotograf(Angajat fotograf) { this.fotograf = fotograf; }

    public Angajat getVideograf() { return videograf; }
    public void setVideograf(Angajat videograf) { this.videograf = videograf; }

    public String getDetaliiSpecifice() {
        return "Denumire eveniment: " + denumire + "\nTip serviciu: " + serviciu + "\nAdresa: " + adresa + "\nOre de filmare: " + oreDeLucru;
    }
}
