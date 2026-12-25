package fotostudio.model;
import fotostudio.enumerari.TipPersoana;

public class Client {
    int idClient;
    private String numeClient;
    private String prenumeClient;
    private String telefonC;
    private String email;
    private TipPersoana tipPers;

    public Client(int idClient, String numeClient, String prenumeClient, String telefonC, String email, TipPersoana tipPers){
        this.idClient = idClient;
        this.numeClient = numeClient;
        this.prenumeClient = prenumeClient;
        this.telefonC = telefonC;
        this.email = email;
        this.tipPers = tipPers;
    }

    public Client(String numeClient, String prenumeClient, String telefonC, TipPersoana tipPers){
        this.numeClient = numeClient;
        this.prenumeClient = prenumeClient;
        this.telefonC = telefonC;
        this.tipPers = tipPers;
    }

    public Client(String numeClient, String prenumeClient, String telefonC, String email, TipPersoana tipPers){
        this.numeClient = numeClient;
        this.prenumeClient = prenumeClient;
        this.telefonC = telefonC;
        this.email = email;
        this.tipPers = tipPers;
    }

    public int getIdClient() { return idClient; }
    public void setIdClient(int idClient) { this.idClient = idClient; }

    public String getNumeC() { return numeClient; }
    public void setNumeC(String numeClient) { this.numeClient = numeClient; }

    public String getPrenumeC() { return prenumeClient; }
    public void setPrenumeC(String prenumeClient) { this.prenumeClient = prenumeClient; }

    public String getTelefonC() { return telefonC; }
    public void setTelefonC(String telefonC) { this.telefonC = telefonC; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public TipPersoana getTipPers() { return tipPers; }
    public void setTipPers(TipPersoana tipPers) { this.tipPers = tipPers; }

    @Override
    public String toString() {
        return String.format(
                "Client [ID: %d] %s %s | Tel: %s | Email: %s | Tip: %s",
                idClient, numeClient, prenumeClient, telefonC, email, tipPers
        );
    }

    public String getNumeCompletClient() {
        return (numeClient + " " + prenumeClient);
    }
}
