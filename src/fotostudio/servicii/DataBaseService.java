package fotostudio.servicii;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import fotostudio.enumerari.EvenimentDenumire;
import fotostudio.enumerari.TipPersoana;
import fotostudio.enumerari.TipSala;
import fotostudio.model.Angajat;
import fotostudio.repository.AngajatDAO;
import fotostudio.servicii.CalcularePretService;
import fotostudio.util.Connect;

public class DataBaseService {
    private final AngajatDAO angajatDAO = new AngajatDAO();

    public void actualizeazaToatePreturileDinSistem() {
        try (Connection conn = Connect.connect()) {
            conn.setAutoCommit(false);

            System.out.println("=== ÎNCEPERE PROCES SINCRONIZARE PREȚURI ===");

            int totalEvenimente = actualizeazaEvenimente(conn);
            int totalStudio = actualizeazaStudio(conn);
            int totalExterior = actualizeazaExterior(conn);

            conn.commit();

            System.out.println("\n=== SINCRONIZARE REUȘITĂ ===");
            System.out.println("Total înregistrări actualizate: " + (totalEvenimente + totalStudio + totalExterior));
            System.out.println("  - Evenimente: " + totalEvenimente);
            System.out.println("  - Ședințe Studio: " + totalStudio);
            System.out.println("  - Ședințe Exterior: " + totalExterior);

        } catch (SQLException e) {
            System.out.println("EROARE CRITICĂ: Sincronizarea a eșuat. Se aplică Rollback.");
            e.printStackTrace();
        }
    }

    // 1. PROCESARE DETALII_EVENIMENT
    private int actualizeazaEvenimente(Connection conn) throws SQLException {
        String sqlSelect = "SELECT de.id_inregistrare, de.tip_eveniment, de.nr_ore, de.id_fotograf, de.id_videograf, c.tip_persoana " +
                "FROM Detalii_eveniment de " +
                "JOIN Inregistrari i ON de.id_inregistrare = i.id_inregistrare " +
                "JOIN Client c ON i.id_client = c.id_client";
        String sqlUpdate = "UPDATE Inregistrari SET pret_final = ? WHERE id_inregistrare = ?";

        int count = 0;
        try (PreparedStatement psSelect = conn.prepareStatement(sqlSelect);
             ResultSet rs = psSelect.executeQuery();
             PreparedStatement psUpdate = conn.prepareStatement(sqlUpdate)) {

            while (rs.next()) {
                int idInreg = rs.getInt("id_inregistrare");
                // Transformăm string-ul din DB (ex: 'Nunta') conform enum-ului (ex: NUNTA)
                EvenimentDenumire tipEv = EvenimentDenumire.valueOf(rs.getString("tip_eveniment").toUpperCase());
                int ore = rs.getInt("nr_ore");
                int idF = rs.getInt("id_fotograf");
                int idV = rs.getInt("id_videograf");
                TipPersoana tipPers = TipPersoana.valueOf(rs.getString("tip_persoana").toUpperCase());

                Angajat fotograf = (idF != 0) ? angajatDAO.gasireDupaId(idF) : null;
                Angajat videograf = (idV != 0) ? angajatDAO.gasireDupaId(idV) : null;

                // Apelăm metoda ta: pretEvenimentUser
                double pret = CalcularePretService.pretEvenimentUser(tipEv, ore, tipPers, fotograf, videograf);

                psUpdate.setDouble(1, pret);
                psUpdate.setInt(2, idInreg);
                psUpdate.addBatch();
                count++;
            }
            psUpdate.executeBatch();
        }
        return count;
    }

    // 2. PROCESARE DETALII_STUDIO
    private int actualizeazaStudio(Connection conn) throws SQLException {
        String sqlSelect = "SELECT ds.id_inregistrare, ds.tip_sala, ds.nr_ore, ds.editare, ds.id_specialist, c.tip_persoana " +
                "FROM Detalii_studio ds " +
                "JOIN Inregistrari i ON ds.id_inregistrare = i.id_inregistrare " +
                "JOIN Client c ON i.id_client = c.id_client";
        String sqlUpdate = "UPDATE Inregistrari SET pret_final = ? WHERE id_inregistrare = ?";

        int count = 0;
        try (PreparedStatement psSelect = conn.prepareStatement(sqlSelect);
             ResultSet rs = psSelect.executeQuery();
             PreparedStatement psUpdate = conn.prepareStatement(sqlUpdate)) {

            while (rs.next()) {
                int idInreg = rs.getInt("id_inregistrare");
                TipSala sala = TipSala.valueOf(rs.getString("tip_sala").toUpperCase());
                int ore = rs.getInt("nr_ore");
                String editare = rs.getString("editare");
                int idSpec = rs.getInt("id_specialist");
                TipPersoana tipPers = TipPersoana.valueOf(rs.getString("tip_persoana").toUpperCase());

                Angajat specialist = (idSpec != 0) ? angajatDAO.gasireDupaId(idSpec) : null;

                // Apelăm metoda ta: pretStudioUser
                double pret = CalcularePretService.pretStudioUser(sala, ore, editare, tipPers, specialist);

                psUpdate.setDouble(1, pret);
                psUpdate.setInt(2, idInreg);
                psUpdate.addBatch();
                count++;
            }
            psUpdate.executeBatch();
        }
        return count;
    }

    // 3. PROCESARE DETALII_EXTERIOR
    private int actualizeazaExterior(Connection conn) throws SQLException {
        String sqlSelect = "SELECT dex.id_inregistrare, dex.nr_ore, dex.editare, dex.id_specialist, c.tip_persoana " +
                "FROM Detalii_exterior dex " +
                "JOIN Inregistrari i ON dex.id_inregistrare = i.id_inregistrare " +
                "JOIN Client c ON i.id_client = c.id_client";
        String sqlUpdate = "UPDATE Inregistrari SET pret_final = ? WHERE id_inregistrare = ?";

        int count = 0;
        try (PreparedStatement psSelect = conn.prepareStatement(sqlSelect);
             ResultSet rs = psSelect.executeQuery();
             PreparedStatement psUpdate = conn.prepareStatement(sqlUpdate)) {

            while (rs.next()) {
                int idInreg = rs.getInt("id_inregistrare");
                int ore = rs.getInt("nr_ore");
                String editare = rs.getString("editare");
                int idSpec = rs.getInt("id_specialist");
                TipPersoana tipPers = TipPersoana.valueOf(rs.getString("tip_persoana").toUpperCase());

                Angajat specialist = (idSpec != 0) ? angajatDAO.gasireDupaId(idSpec) : null;

                // Apelăm metoda ta: pretExteriorUser
                double pret = CalcularePretService.pretExteriorUser(ore, editare, tipPers, specialist);

                psUpdate.setDouble(1, pret);
                psUpdate.setInt(2, idInreg);
                psUpdate.addBatch();
                count++;
            }
            psUpdate.executeBatch();
        }
        return count;
    }
}