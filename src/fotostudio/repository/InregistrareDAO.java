package fotostudio.repository;

import fotostudio.enumerari.TipInregistrare;
import fotostudio.model.Inregistrare;
import fotostudio.util.Connect;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class InregistrareDAO {
    private StudioDAO studioDAO = new StudioDAO();
    private EvenimentDAO evenimentDAO = new EvenimentDAO();
    private ExteriorDAO exteriorDAO = new ExteriorDAO();

    public int adaugaInregistrare(Inregistrare i) {
        String sql = "INSERT INTO Inregistrari " +
                "(id_client, data_programare, pret_final, tip_inregistrare) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection conn = Connect.connect();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, i.getClient().getIdClient());
            ps.setDate(2, Date.valueOf(i.getDataProgramare()));
            ps.setDouble(3, i.getPretFinal());
            ps.setString(4, i.getTip().name());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public boolean stergeInregistrare(int id) {
        String sql = "DELETE FROM Inregistrari WHERE id_inregistrare = ?";

        try (Connection conn = Connect.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean esteInViitor(int id) {
        String sql = "SELECT data_programare FROM Inregistrari WHERE id_inregistrare = ?";

        try (Connection conn = Connect.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                LocalDate data = rs.getDate("data_programare").toLocalDate();
                return !data.isBefore(LocalDate.now());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void updateData(int id, LocalDate dataNoua) {
        String sql = "UPDATE Inregistrari SET data_programare = ? WHERE id_inregistrare = ?";

        try (Connection conn = Connect.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(dataNoua));
            ps.setInt(2, id);

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updatePret(int id, double pret) {
        String sql = "UPDATE Inregistrari SET pret_final = ? WHERE id_inregistrare = ?";

        try (Connection conn = Connect.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, pret);
            ps.setInt(2, id);

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public TipInregistrare getTipInregistrare(int id) {
        String sql = "SELECT tip_inregistrare " +
                "FROM Inregistrari " +
                "WHERE id_inregistrare = ?";

        try (Connection conn = Connect.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return TipInregistrare.valueOf(rs.getString("tip_inregistrare").toUpperCase());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Inregistrare> getByInterval(LocalDate start, LocalDate end) {
        List<Inregistrare> lista = new ArrayList<>();

        String sql = "SELECT i.*, c.*, " +
                        // STUDIO
                        "s.tip_sala, s.nr_ore AS studio_ore, " +
                        "s.editare AS studio_editare, s.id_specialist AS studio_id_specialist, " +
                        "ast.nume_angajat AS studio_nume, " +
                        "ast.prenume_angajat AS studio_prenume, " +
                        "ast.experienta AS studio_experienta, " +

                        // EVENIMENT
                        "e.tip_eveniment, e.nr_ore AS eveniment_ore, " +
                        "e.adresa AS eveniment_adresa, " +
                        "e.id_fotograf, e.id_videograf, " +
                        "f.nume_angajat AS fotograf_nume, " +
                        "f.prenume_angajat AS fotograf_prenume, " +
                        "f.experienta AS fotograf_experienta, " +
                        "v.nume_angajat AS videograf_nume, " +
                        "v.prenume_angajat AS videograf_prenume, " +
                        "v.experienta AS videograf_experienta, " +

                        // EXTERIOR
                        "ex.adresa AS exterior_adresa, " +
                        "ex.nr_ore AS exterior_ore, " +
                        "ex.editare AS exterior_editare, " +
                        "ex.id_specialist AS exterior_id_specialist, " +
                        "aex.nume_angajat AS exterior_nume, " +
                        "aex.prenume_angajat AS exterior_prenume, " +
                        "aex.experienta AS exterior_experienta " +

                        "FROM Inregistrari i " +
                        "JOIN Client c ON i.id_client = c.id_client " +

                        // studio
                        "LEFT JOIN Detalii_studio s ON i.id_inregistrare = s.id_inregistrare " +
                        "LEFT JOIN Angajat ast ON s.id_specialist = ast.id_angajat " +

                        // eveniment
                        "LEFT JOIN Detalii_eveniment e ON i.id_inregistrare = e.id_inregistrare " +
                        "LEFT JOIN Angajat f ON e.id_fotograf = f.id_angajat " +
                        "LEFT JOIN Angajat v ON e.id_videograf = v.id_angajat " +

                        // exterior
                        "LEFT JOIN Detalii_exterior ex ON i.id_inregistrare = ex.id_inregistrare " +
                        "LEFT JOIN Angajat aex ON ex.id_specialist = aex.id_angajat " +

                        "WHERE i.data_programare BETWEEN ? AND ? " +
                        "ORDER BY i.id_inregistrare";

        try (Connection conn = Connect.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(start));
            ps.setDate(2, Date.valueOf(end));

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                lista.add(mapFull(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public Inregistrare gasireDupaId(int id) {
        String sql = "SELECT i.*, c.*, " +
                        // STUDIO
                        "s.tip_sala, s.nr_ore AS studio_ore, " +
                        "s.editare AS studio_editare, s.id_specialist AS studio_id_specialist, " +
                        "ast.nume_angajat AS studio_nume, " +
                        "ast.prenume_angajat AS studio_prenume, " +
                        "ast.experienta AS studio_experienta, " +

                        // EVENIMENT
                        "e.tip_eveniment, e.nr_ore AS eveniment_ore, " +
                        "e.adresa AS eveniment_adresa, " +
                        "e.id_fotograf, e.id_videograf, " +
                        "f.nume_angajat AS fotograf_nume, " +
                        "f.prenume_angajat AS fotograf_prenume, " +
                        "f.experienta AS fotograf_experienta, " +
                        "v.nume_angajat AS videograf_nume, " +
                        "v.prenume_angajat AS videograf_prenume, " +
                        "v.experienta AS videograf_experienta, " +

                        // EXTERIOR
                        "ex.adresa AS exterior_adresa, " +
                        "ex.nr_ore AS exterior_ore, " +
                        "ex.editare AS exterior_editare, " +
                        "ex.id_specialist AS exterior_id_specialist, " +
                        "aex.nume_angajat AS exterior_nume, " +
                        "aex.prenume_angajat AS exterior_prenume, " +
                        "aex.experienta AS exterior_experienta " +

                        "FROM Inregistrari i " +
                        "JOIN Client c ON i.id_client = c.id_client " +

                        // studio
                        "LEFT JOIN Detalii_studio s ON i.id_inregistrare = s.id_inregistrare " +
                        "LEFT JOIN Angajat ast ON s.id_specialist = ast.id_angajat " +

                        // eveniment
                        "LEFT JOIN Detalii_eveniment e ON i.id_inregistrare = e.id_inregistrare " +
                        "LEFT JOIN Angajat f ON e.id_fotograf = f.id_angajat " +
                        "LEFT JOIN Angajat v ON e.id_videograf = v.id_angajat " +

                        // exterior
                        "LEFT JOIN Detalii_exterior ex ON i.id_inregistrare = ex.id_inregistrare " +
                        "LEFT JOIN Angajat aex ON ex.id_specialist = aex.id_angajat " +
                        "WHERE i.id_inregistrare = ?";

        try (Connection conn = Connect.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapFull(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Inregistrare mapFull(ResultSet rs) throws SQLException {
        String tip = rs.getString("tip_inregistrare").toUpperCase();

        switch (tip) {
            case "STUDIO":
                return studioDAO.mapStudio(rs);
            case "EVENIMENT":
                return evenimentDAO.mapEveniment(rs);
            case "EXTERIOR":
                return exteriorDAO.mapExterior(rs);
            default:
                throw new RuntimeException("Tip necunoscut!");
        }
    }
}