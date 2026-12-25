package fotostudio.repository;

import fotostudio.enumerari.TipPersoana;
import fotostudio.interfete.GenericRepository;
import fotostudio.model.Client;
import fotostudio.util.Connect;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class ClientDAO implements GenericRepository<Client> {

    @Override
    public List<Client> afisareToti() {
        List<Client> lista = new ArrayList<>();
        String sql = "SELECT id_client, nume_client, prenume_client, telefon, email, tip_persoana FROM Client";

        try( Connection conn = Connect.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(mapRowToClient(rs));
            }
        } catch (SQLException e){
            System.out.println("Eroare la extragerea datelor.");
        }
        return lista;
    }

    @Override
    public void adaugare(Client client) {
        System.out.println("Metoda neutilizata de override.");
    }

    public int adaugareNoua(Client client) {
        String sql = "INSERT INTO Client (nume_client, prenume_client, telefon, email, tip_persoana) VALUES (?, ?, ?, ?, ?) RETURNING id_client";

        try( Connection conn = Connect.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, client.getNumeC());
            pstmt.setString(2, client.getPrenumeC());
            pstmt.setString(3, client.getTelefonC());
            pstmt.setString(4, client.getEmail());
            pstmt.setString(5, client.getTipPers().name());

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    //Metoda este utilizata doar cu scop de verificare a rularii altor componente
    @Override
    public void stergere(int id) {
        String sql = "DELETE FROM Client WHERE id_client = ?";

        try (Connection conn = Connect.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int randuriAfectate = pstmt.executeUpdate();
            if (randuriAfectate > 0) {
                System.out.println("Clientul cu ID-ul " + id + " a fost șters.");
            } else {
                System.out.println("Nu s-a găsit niciun client cu ID-ul " + id + ".");
            }
        } catch (SQLException e) {
            System.err.println("Nu s-a putut șterge clientul.");
        }
    }

    public void stergereDezactivata(int id) {
        throw new UnsupportedOperationException("\n------------------------------------------------------------------" +
                                                "\n[NOTIFICARE]: Operația de ștergere a clienților este DEZACTIVATĂ." +
                                                "\nMotiv: Integritatea datelor financiare și istoricul programărilor." +
                                                "\n------------------------------------------------------------------");
    }

    @Override
    public Client gasireDupaId(int idClient) {
        String sql = "SELECT * FROM Client WHERE id_client = ?";
        try( Connection conn = Connect.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idClient);
            try(ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapRowToClient(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Eroare la căutarea clientului.");
        }
        return null;
    }

    @Override
    public void modificare(Client client) {
        String sql = "UPDATE Client SET nume_client = ?, prenume_client = ?, telefon = ?, email = ?, tip_persoana = ? WHERE id_client = ?";

        try (Connection conn = Connect.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, client.getNumeC());
            pstmt.setString(2, client.getPrenumeC());
            pstmt.setString(3, client.getTelefonC());
            pstmt.setString(4, client.getEmail());
            pstmt.setString(5, client.getTipPers().name());
            pstmt.setInt(6, client.getIdClient());

            int success = pstmt.executeUpdate();
            if (success > 0) {
                System.out.println("Modificările au fost salvate cu succes!");
            }
        } catch (SQLException e) {
            System.err.println("Eroare la salvarea modificărilor.");
        }
    }

    public Client gasireDupaNumePrenume(String nume, String prenume){
        String sql = "SELECT * FROM Client WHERE nume_client = ? AND prenume_client = ?";
        try( Connection conn = Connect.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, nume);
            pstmt.setString(2, prenume);

            try(ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapRowToClient(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Eroare la căutarea clientului.");
        }
        return null;
    }

    public Client gasireDupaTelefon(String telefon){
        String sql = "SELECT * FROM Client WHERE telefon = ?";
        try( Connection conn = Connect.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, telefon);

            try(ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapRowToClient(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Eroare la căutarea clientului.");
        }
        return null;
    }

    public Client gasireDupaEmail(String email){
        String sql = "SELECT * FROM Client WHERE email = ?";
        try( Connection conn = Connect.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);

            try(ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapRowToClient(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Eroare la căutarea clientului.");
        }
        return null;
    }


    private Client mapRowToClient(ResultSet rs) throws SQLException {
        return new Client(
                rs.getInt("id_client"),
                rs.getString("nume_client"),
                rs.getString("prenume_client"),
                rs.getString("telefon"),
                rs.getString("email"),
                TipPersoana.valueOf(rs.getString("tip_persoana").toUpperCase())
        );
    }

}
