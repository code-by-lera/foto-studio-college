package fotostudio.repository;

import fotostudio.enumerari.EvenimentDenumire;
import fotostudio.enumerari.TipInregistrare;
import fotostudio.enumerari.TipPersoana;
import fotostudio.enumerari.TipServiciu;
import fotostudio.model.Adresa;
import fotostudio.model.Angajat;
import fotostudio.model.Client;
import fotostudio.model.TipEveniment;
import fotostudio.util.Connect;
import java.util.*;
import java.sql.*;

public class EvenimentDAO {

    public List<TipEveniment> getToateEvenimente() {
        List<TipEveniment> lista = new ArrayList<>();

        String sql = "SELECT i.id_inregistrare, i.data_programare, i.pret_final, " +
                        "c.id_client, c.nume_client, c.prenume_client, c.telefon, c.email, c.tip_persoana, " +
                        "e.tip_eveniment, e.tip_serviciu, e.adresa, e.nr_ore, " +
                        "af.nume_angajat AS fotograf_nume, af.prenume_angajat AS fotograf_prenume, " +
                        "av.nume_angajat AS videograf_nume, av.prenume_angajat AS videograf_prenume " +
                        "FROM Inregistrari i " +
                        "JOIN Client c ON i.id_client = c.id_client " +
                        "JOIN Detalii_eveniment e ON i.id_inregistrare = e.id_inregistrare " +
                        "LEFT JOIN Angajat af ON e.id_fotograf = af.id_angajat " +
                        "LEFT JOIN Angajat av ON e.id_videograf = av.id_angajat";
        try (Connection conn = Connect.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapEveniment(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public void adaugaEveniment(TipEveniment eveniment) {
        InregistrareDAO inregistrareDAO = new InregistrareDAO();
        int idInregistrare = inregistrareDAO.adaugaInregistrare(eveniment);

        if (idInregistrare == -1) {
            System.out.println("Eroare la inserarea înregistrării!");
            return;
        }

        String sql = "INSERT INTO Detalii_eveniment (id_inregistrare, tip_eveniment, id_fotograf, id_videograf, nr_ore, adresa) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Connect.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idInregistrare);
            ps.setString(2, eveniment.getDenumire().name());

            if (eveniment.getFotograf() != null) {
                ps.setInt(3, eveniment.getFotograf().getIdAngajat());
            } else {
                ps.setNull(3, Types.INTEGER);
            }

            if (eveniment.getVideograf() != null) {
                ps.setInt(4, eveniment.getVideograf().getIdAngajat());
            } else {
                ps.setNull(4, Types.INTEGER);
            }

            ps.setInt(5, eveniment.getOreDeLucru());
            ps.setString(6, eveniment.getAdresa().toString());

            ps.executeUpdate();
            System.out.println("Eveniment adăugat cu succes!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public TipEveniment gasireDupaId(int id) {
        String sql = "SELECT i.id_inregistrare, i.data_programare, i.pret_final, " +
                        "c.id_client, c.nume_client, c.prenume_client, c.telefon, c.email, c.tip_persoana, " +

                        "e.tip_eveniment, e.adresa, e.nr_ore, e.id_fotograf, e.id_videograf, " +

                        "af.nume_angajat AS fotograf_nume, " +
                        "af.prenume_angajat AS fotograf_prenume, " +
                        "af.experienta AS fotograf_experienta, " +

                        "av.nume_angajat AS videograf_nume, " +
                        "av.prenume_angajat AS videograf_prenume, " +
                        "av.experienta AS videograf_experienta " +

                        "FROM Inregistrari i " +
                        "JOIN Client c ON i.id_client = c.id_client " +
                        "JOIN Detalii_eveniment e ON i.id_inregistrare = e.id_inregistrare " +
                        "LEFT JOIN Angajat af ON e.id_fotograf = af.id_angajat " +
                        "LEFT JOIN Angajat av ON e.id_videograf = av.id_angajat " +
                        "WHERE i.id_inregistrare = ?";

        try (Connection conn = Connect.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapEveniment(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean stergeEveniment(int id) {
        String sql = "DELETE FROM Detalii_eveniment WHERE id_inregistrare = ?";

        try (Connection conn = Connect.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void modificareEveniment(int id, TipEveniment e) {
        String sql = "UPDATE Detalii_eveniment SET " +
                        "tip_eveniment = ?, " +
                        "adresa = ?, " +
                        "nr_ore = ? " +
                        "WHERE id_inregistrare = ?";

        try (Connection conn = Connect.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, e.getDenumire().name());
            ps.setString(2, e.getAdresa().toString());
            ps.setInt(3, e.getOreDeLucru());
            ps.setInt(4, id);

            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    TipEveniment mapEveniment(ResultSet rs) throws SQLException {
        Client client = new Client(
                rs.getInt("id_client"),
                rs.getString("nume_client"),
                rs.getString("prenume_client"),
                rs.getString("telefon"),
                rs.getString("email"),
                TipPersoana.valueOf(rs.getString("tip_persoana").toUpperCase())
        );

        int oreLucru = hasColumn(rs, "eveniment_ore") ? rs.getInt("eveniment_ore") : rs.getInt("nr_ore");
        String adresaText = hasColumn(rs, "eveniment_adresa") ? rs.getString("eveniment_adresa") : rs.getString("adresa");

        java.sql.ResultSetMetaData metaData = rs.getMetaData();
        boolean areFotograf = false;
        boolean areVideograf = false;

        for (int i = 1; i <= metaData.getColumnCount(); i++) {
            String colName = metaData.getColumnLabel(i);
            if ("fotograf_nume".equalsIgnoreCase(colName)) areFotograf = true;
            if ("videograf_nume".equalsIgnoreCase(colName)) areVideograf = true;
        }

        Angajat fotograf = null;
        if (areFotograf && rs.getString("fotograf_nume") != null) {
            fotograf = new Angajat(
                            rs.getString("fotograf_nume"),
                            rs.getString("fotograf_prenume"),
                            rs.getInt("fotograf_experienta")
            );
        }

        Angajat videograf = null;
        if (areVideograf && rs.getString("videograf_nume") != null) {
            videograf = new Angajat(
                    rs.getString("videograf_nume"),
                    rs.getString("videograf_prenume"),
                    rs.getInt("videograf_experienta")
            );
        }

        Integer idFotograf = (Integer) rs.getObject("id_fotograf");
        Integer idVideograf = (Integer) rs.getObject("id_videograf");

        TipServiciu tipServiciu;

        if (idFotograf != null && idVideograf != null) {
            tipServiciu = TipServiciu.PACHET;
        } else if (idFotograf != null) {
            tipServiciu = TipServiciu.FOTOGRAF;
        } else {
            tipServiciu = TipServiciu.VIDEOGRAF;
        }

        String tipEvenimentStr = rs.getString("tip_eveniment");
        EvenimentDenumire tipEv = null;

        if (tipEvenimentStr != null) {
            tipEv = EvenimentDenumire.valueOf(tipEvenimentStr.toUpperCase());
        }

        return new TipEveniment(
                rs.getInt("id_inregistrare"),
                client,
                rs.getDate("data_programare").toLocalDate(),
                rs.getDouble("pret_final"),
                TipInregistrare.EVENIMENT,
               // EvenimentDenumire.valueOf(rs.getString("tip_eveniment").toUpperCase()),
                tipEv,
                tipServiciu,
                mapAdresa(adresaText),
                oreLucru,
                fotograf,
                videograf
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

    private Adresa mapAdresa(String adresaDB) {
        if (adresaDB == null || adresaDB.isEmpty()) {
            return new Adresa("Chișinău", "În aer liber", 0);
        }

        String[] parts = adresaDB.split(", ");
        try {
            String oras = parts[0].trim();
            String strada = parts.length > 1 ? parts[1].trim() : "Locație Exterior";
            int numar = parts.length > 2 ? Integer.parseInt(parts[2].trim()) : 0;
            return new Adresa(oras, strada, numar);
        } catch (Exception e) {
            return new Adresa("Chișinău", adresaDB, 0);
        }
    }
}

