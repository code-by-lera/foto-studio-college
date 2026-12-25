package fotostudio.repository;

import fotostudio.enumerari.TipInregistrare;
import fotostudio.enumerari.TipPersoana;
import fotostudio.model.Adresa;
import fotostudio.model.Angajat;
import fotostudio.model.Client;
import fotostudio.model.TipExterior;
import fotostudio.util.Connect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExteriorDAO {

    public List<TipExterior> getToateExterior() {
        List<TipExterior> lista = new ArrayList<>();

        String sql = "SELECT i.id_inregistrare, i.data_programare, i.pret_final, " +
                        "c.id_client, c.nume_client, c.prenume_client, c.telefon, c.email, c.tip_persoana, " +
                        "e.adresa, e.nr_ore, e.editare, " +
                        "a.nume_angajat AS nume_angajat, a.prenume_angajat AS prenume_angajat " +
                        "FROM Inregistrari i " +
                        "JOIN Client c ON i.id_client = c.id_client " +
                        "JOIN Detalii_exterior e ON i.id_inregistrare = e.id_inregistrare " +
                        "LEFT JOIN Angajat a ON e.id_specialist = a.id_angajat";

        try (Connection conn = Connect.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapExterior(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public void adaugaExterior(TipExterior exterior) {
        InregistrareDAO inregistrareDAO = new InregistrareDAO();
        int id = inregistrareDAO.adaugaInregistrare(exterior);

        if (id == -1) {
            System.out.println("Eroare la inserarea înregistrării!");
            return;
        }

        String sql = "INSERT INTO Detalii_exterior (id_inregistrare, id_specialist, adresa, nr_ore, editare) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Connect.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            if (exterior.getSpecialist() != null) {
                ps.setInt(2, exterior.getSpecialist().getIdAngajat());
            } else {
                ps.setNull(2, Types.INTEGER);
            }

            ps.setString(3, exterior.getAdresa().toString());
            ps.setInt(4, exterior.getOreDeLucru());
            ps.setString(5, exterior.getEditate());

            ps.executeUpdate();

            System.out.println("Ședință exterior adăugată cu succes!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public TipExterior gasireDupaId(int id) {
        String sql = "SELECT i.id_inregistrare, i.data_programare, i.pret_final, " +
                        "c.id_client, c.nume_client, c.prenume_client, c.telefon, c.email, c.tip_persoana, " +

                        "e.adresa AS exterior_adresa, " +
                        "e.nr_ore AS exterior_ore, " +
                        "e.editare AS exterior_editare, " +

                        "a.nume_angajat AS exterior_nume, " +
                        "a.prenume_angajat AS exterior_prenume, " +
                        "a.experienta AS exterior_experienta " +

                        "FROM Inregistrari i " +
                        "JOIN Client c ON i.id_client = c.id_client " +
                        "JOIN Detalii_exterior e ON i.id_inregistrare = e.id_inregistrare " +
                        "LEFT JOIN Angajat a ON e.id_specialist = a.id_angajat " +
                        "WHERE i.id_inregistrare = ?";

        try (Connection conn = Connect.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapExterior(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean stergeExterior(int id) {

        String sql = "DELETE FROM Detalii_exterior WHERE id_inregistrare = ?";

        try (Connection conn = Connect.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void modificareExterior(int id, TipExterior e) {
        String sql = "UPDATE Detalii_exterior SET " +
                        "adresa = ?, " +
                        "nr_ore = ?, " +
                        "editare = ? " +
                        "WHERE id_inregistrare = ?";

        try (Connection conn = Connect.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, e.getAdresa().toString());
            ps.setInt(2, e.getOreDeLucru());
            ps.setString(3, e.getEditate());
            ps.setInt(4, id);

            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    TipExterior mapExterior(ResultSet rs) throws SQLException {
        Client client = new Client(
                rs.getInt("id_client"),
                rs.getString("nume_client"),
                rs.getString("prenume_client"),
                rs.getString("telefon"),
                rs.getString("email"),
                TipPersoana.valueOf(rs.getString("tip_persoana").toUpperCase())
        );

        String adresaText = hasColumn(rs, "exterior_adresa") ? rs.getString("exterior_adresa") : rs.getString("adresa");
        int oreLucru = hasColumn(rs, "exterior_ore") ? rs.getInt("exterior_ore") : rs.getInt("nr_ore");
        String editareText = hasColumn(rs, "exterior_editare") ? rs.getString("exterior_editare") : rs.getString("editare");

        Angajat specialist = null;
        if (rs.getString("exterior_nume") != null) {
            specialist = new Angajat(
                    rs.getString("exterior_nume"),
                    rs.getString("exterior_prenume"),
                    rs.getInt("exterior_experienta")
            );
        }

        return new TipExterior(
                rs.getInt("id_inregistrare"),
                client,
                rs.getDate("data_programare").toLocalDate(),
                rs.getDouble("pret_final"),
                TipInregistrare.EXTERIOR,
                mapAdresa(adresaText),
                oreLucru,
                editareText,
                specialist
        );
    }

    private Adresa mapAdresa(String adresaDB) {
        if (adresaDB == null || adresaDB.isEmpty()) {
            return new Adresa("Chișinău", "În aer liber", 0);
        }

        String[] parts = adresaDB.split(",");
        try {
            String oras = parts[0].trim();
            String strada = parts.length > 1 ? parts[1].trim() : "Locație Exterior";
            int numar = parts.length > 2 ? Integer.parseInt(parts[2].trim()) : 0;
            return new Adresa(oras, strada, numar);
        } catch (Exception e) {
            return new Adresa("Chișinău", adresaDB, 0);
        }
    }

    private boolean hasColumn(ResultSet rs, String columnName) throws SQLException {
        ResultSetMetaData metaData = rs.getMetaData();
        int columns = metaData.getColumnCount();
        for (int x = 1; x <= columns; x++) {
            if (columnName.equalsIgnoreCase(metaData.getColumnLabel(x))) {
                return true;
            }
        }
        return false;
    }
}
