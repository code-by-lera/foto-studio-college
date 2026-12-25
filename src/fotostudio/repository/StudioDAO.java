package fotostudio.repository;

import fotostudio.enumerari.TipInregistrare;
import fotostudio.enumerari.TipPersoana;
import fotostudio.enumerari.TipSala;
import fotostudio.model.Angajat;
import fotostudio.model.Client;
import fotostudio.model.TipStudio;
import fotostudio.util.Connect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudioDAO {

    public List<TipStudio> getToateStudio() {
        List<TipStudio> lista = new ArrayList<>();

        String sql = "SELECT i.id_inregistrare, i.data_programare, i.pret_final, " +
                "c.id_client, c.nume_client, c.prenume_client, c.telefon, c.email, c.tip_persoana, " +
                "s.tip_sala, s.nr_ore, s.editare, " +
                "a.nume_angajat AS nume_angajat, a.prenume_angajat AS prenume_angajat " +
                "FROM Inregistrari i " +
                "JOIN Client c ON i.id_client = c.id_client " +
                "JOIN Detalii_studio s ON i.id_inregistrare = s.id_inregistrare " +
                "LEFT JOIN Angajat a ON s.id_specialist = a.id_angajat";

        try (Connection conn = Connect.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapStudio(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public void adaugaStudio(TipStudio studio) {
        InregistrareDAO inregistrareDAO = new InregistrareDAO();
        int id = inregistrareDAO.adaugaInregistrare(studio);

        if (id == -1) {
            System.out.println("Eroare la inserarea înregistrării!");
            return;
        }

        String sql = "INSERT INTO Detalii_studio (id_inregistrare, id_specialist, tip_sala, nr_ore, editare) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Connect.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setInt(2, studio.getSpecialist().getIdAngajat());
            ps.setString(3, studio.getSala().name());
            ps.setInt(4, studio.getOreDeLucru());
            ps.setString(5, studio.getEditate());

            ps.executeUpdate();

            System.out.println("Studio adăugat cu succes!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public TipStudio gasireDupaId(int id) {
        String sql = "SELECT i.id_inregistrare, i.data_programare, i.pret_final, " +
                        "c.id_client, c.nume_client, c.prenume_client, c.telefon, c.email, c.tip_persoana, " +

                        "s.tip_sala, s.nr_ore AS studio_ore, s.editare AS studio_editare, " +
                        "s.id_specialist AS studio_id_specialist, " +

                        "a.nume_angajat AS studio_nume, " +
                        "a.prenume_angajat AS studio_prenume, " +
                        "a.experienta AS studio_experienta " +

                        "FROM Inregistrari i " +
                        "JOIN Client c ON i.id_client = c.id_client " +
                        "JOIN Detalii_studio s ON i.id_inregistrare = s.id_inregistrare " +
                        "LEFT JOIN Angajat a ON s.id_specialist = a.id_angajat " +
                        "WHERE i.id_inregistrare = ?";

        try (Connection conn = Connect.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapStudio(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean stergeStudio(int id) {
        String sql = "DELETE FROM Detalii_studio WHERE id_inregistrare = ?";

        try (Connection conn = Connect.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void modificareStudio(int id, TipStudio s) {
        String sql = "UPDATE Detalii_studio SET " +
                        "nr_ore = ?, " +
                        "editare = ?, " +
                        "tip_sala = ? " +
                        "WHERE id_inregistrare = ?";

        try (Connection conn = Connect.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, s.getOreDeLucru());
            ps.setString(2, s.getEditate());
            ps.setString(3, s.getSala().name());
            ps.setInt(4, id);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    TipStudio mapStudio(ResultSet rs) throws SQLException {
        Client client = new Client(
                rs.getInt("id_client"),
                rs.getString("nume_client"),
                rs.getString("prenume_client"),
                rs.getString("telefon"),
                rs.getString("email"),
                TipPersoana.valueOf(rs.getString("tip_persoana").toUpperCase())
        );

        int oreLucru = hasColumn(rs, "studio_ore") ? rs.getInt("studio_ore") : rs.getInt("nr_ore");
        String editareText = hasColumn(rs, "studio_editare") ? rs.getString("studio_editare") : rs.getString("editare");

        Angajat fotograf = null;
        int idSpec = rs.getInt("studio_id_specialist");

        if (!rs.wasNull()) {
            fotograf = new Angajat(
                    rs.getString("studio_nume"),
                    rs.getString("studio_prenume"),
                    rs.getInt("studio_experienta")
            );
        }

        return new TipStudio(
                rs.getInt("id_inregistrare"),
                client,
                rs.getDate("data_programare").toLocalDate(),
                rs.getDouble("pret_final"),
                TipInregistrare.STUDIO,
                fotograf,
                TipSala.valueOf(rs.getString("tip_sala")),
                oreLucru,
                editareText
        );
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