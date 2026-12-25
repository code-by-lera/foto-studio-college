package fotostudio.model;

import fotostudio.enumerari.TipInregistrare;

import java.time.LocalDate;

public abstract class Inregistrare {
    protected int idInregistrare;
    Client client;
    private LocalDate dataProgramare;
    private double pretFinal;
    private TipInregistrare tip;

    public Inregistrare(int idInregistrare, Client client, LocalDate dataProgramare, double pretFinal, TipInregistrare tip) {
        this.idInregistrare = idInregistrare;
        this.client = client;
        this.dataProgramare = dataProgramare;
        this.pretFinal = pretFinal;
        this.tip = tip;
    }

    public int getIdInregistrare() { return idInregistrare; }
    public void setIdInregistrare(int idInregistrare) { this.idInregistrare = idInregistrare; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    public LocalDate getDataProgramare() { return dataProgramare; }
    public void setDataProgramare(LocalDate dataProgramare) { this.dataProgramare = dataProgramare; }

    public double getPretFinal() { return pretFinal; }
    public void setPretFinal(double pretFinal) { this.pretFinal = pretFinal; }

    public TipInregistrare getTip() { return tip; }
    public void setTip(TipInregistrare tip) { this.tip = tip; }

    public abstract String getDetaliiSpecifice();

    @Override
    public String toString() {
        return String.format("ID: %d | Tip: %s | Data: %s | Client: %s | Pret: %.2f MDL | %s",
                idInregistrare, tip, dataProgramare, client.getNumeCompletClient(), pretFinal, getDetaliiSpecifice());
    }
}
