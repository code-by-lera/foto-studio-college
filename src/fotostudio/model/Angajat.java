package fotostudio.model;

public class Angajat {
    int idAngajat;
    private String numeAngajat;
    private String prenumeAngajat;
    String functie;
    private String telefonA;
    int experienta;

    public Angajat(int idAngajat, String numeAngajat, String prenumeAngajat, String functie, String telefonA, int experienta){
        this.idAngajat = idAngajat;
        this.numeAngajat = numeAngajat;
        this.prenumeAngajat = prenumeAngajat;
        this.functie = functie;
        this.telefonA = telefonA;
        this.experienta = experienta;
    }

    public Angajat(String numeAngajat, String prenumeAngajat, String functie, int experienta){
        this.numeAngajat = numeAngajat;
        this.prenumeAngajat = prenumeAngajat;
        this.functie = functie;
        this.experienta = experienta;
    }

    public Angajat(String numeAngajat, String prenumeAngajat, int experienta){
        this.numeAngajat = numeAngajat;
        this.prenumeAngajat = prenumeAngajat;
        this.experienta = experienta;
    }

    public int getIdAngajat() { return idAngajat; }

    public String getNumeA() { return numeAngajat; }
    public void setNumeA(String numeAngajat) { this.numeAngajat = numeAngajat; }

    public String getPrenumeA() { return prenumeAngajat; }
    public void setPrenumeA(String prenumeAngajat) { this.prenumeAngajat = prenumeAngajat; }

    public String getFunctie() { return functie; }
    public void setFunctie(String functie) { this.functie = functie; }

    public String getTelefonA() { return telefonA; }
    public void setTelefonA(String telefon) { this.telefonA = telefonA; }

    public int getExperienta(){ return experienta; }
    public void setExperienta(int experienta) { this.experienta = experienta; }

    @Override
    public String toString() {
        return String.format(
                "Angajat [ID: %d] %s %s | Funcție: %s | Tel: %s | Experiență: %d ani",
                idAngajat, numeAngajat, prenumeAngajat, functie, telefonA, experienta
        );
    }

    public String getNumeCompletAngajat() {
        return (numeAngajat + " " + prenumeAngajat);
    }

}
