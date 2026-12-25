package fotostudio.repository;

import fotostudio.interfete.GenericRepository;
import fotostudio.model.Angajat;
import fotostudio.util.Connect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AngajatDAO implements GenericRepository<Angajat> {

    @Override
    public List<Angajat> afisareToti(){
        List<Angajat> lista = new ArrayList<>();
        String sql = "SELECT id_angajat, nume_angajat, prenume_angajat, functie, telefon, experienta FROM Angajat";

        try(Connection conn = Connect.connect();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(mapRowToAngajat(rs));
            }
        } catch (SQLException e){
            System.out.println("Eroare la extragerea datelor.");
        }
        return lista;
    }

    @Override
    public void adaugare(Angajat angajat) {
        String sql = "INSERT INTO Angajat (nume_angajat, prenume_angajat, functie, telefon, experienta) VALUES (?, ?, ?, ?, ?)";

        try( Connection conn = Connect.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, angajat.getNumeA());
            pstmt.setString(2, angajat.getPrenumeA());
            pstmt.setString(3, angajat.getFunctie());
            pstmt.setString(4, angajat.getTelefonA());
            pstmt.setInt(5, angajat.getExperienta());

            pstmt.executeUpdate();
            System.out.println("Angajatul a fost salvat cu succes!");
        } catch (SQLException e) {
            System.out.println("Eroare la salvarea angjatului.");
        }
    }

    @Override
    public void stergere(int id) {
        String sql = "DELETE FROM Angajat WHERE id_angajat = ?";

        try (Connection conn = Connect.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int randuriAfectate = pstmt.executeUpdate();
            if (randuriAfectate > 0) {
                System.out.println("Angajatul cu ID-ul " + id + " a fost șters.");
            } else {
                System.out.println("Nu s-a găsit niciun angajat cu ID-ul " + id + ".");
            }
        } catch (SQLException e) {
            System.err.println("Nu s-a putut șterge angajatul.");
        }
    }

    @Override
    public Angajat gasireDupaId(int id) {
        String sql = "SELECT * FROM Angajat WHERE id_angajat = ?";
        try( Connection conn = Connect.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            try(ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapRowToAngajat(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Eroare la căutarea angajatului.");
        }
        return null;
    }

    @Override
    public void modificare(Angajat angajat) {
        String sql = "UPDATE Angajat SET nume_angajat = ?, prenume_angajat = ?, functie = ?, telefon = ?, experienta = ? WHERE id_angajat= ?";

        try (Connection conn = Connect.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, angajat.getNumeA());
            pstmt.setString(2, angajat.getPrenumeA());
            pstmt.setString(3, angajat.getFunctie());
            pstmt.setString(4, angajat.getTelefonA());
            pstmt.setInt(5, angajat.getExperienta());
            pstmt.setInt(6, angajat.getIdAngajat());

            int success = pstmt.executeUpdate();
            if (success > 0) {
                System.out.println("Modificările au fost salvate cu succes!");
            }
        } catch (SQLException e) {
            System.err.println("Eroare la salvarea modificărilor.");
        }
    }

    public List<Angajat> afisareDupaFunctie(String functie) {
        List<Angajat> lista = new ArrayList<>();
        String sql = "SELECT * FROM Angajat WHERE functie = ?";

        try (Connection conn = Connect.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, functie);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapRowToAngajat(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Eroare la căutarea angajaților.");
        }
        return lista;
    }

    public List<Angajat> getFotografi() {
        return afisareDupaFunctie("fotograf");
    }

    public List<Angajat> getVideografi() {
        return afisareDupaFunctie("videograf");
    }

    public Angajat getRandomFotograf() {
        List<Angajat> lista = getFotografi();
        if (lista.isEmpty()) return null;
        return lista.get(new Random().nextInt(lista.size()));
    }

    public Angajat getRandomVideograf() {
        List<Angajat> lista = getVideografi();
        if (lista.isEmpty()) return null;
        return lista.get(new Random().nextInt(lista.size()));
    }

    public List<Angajat> afisareDupaFunctieUser(String functie) {
        List<Angajat> lista = new ArrayList<>();
        String sql = "SELECT * FROM Angajat WHERE functie = ?";

        try (Connection conn = Connect.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, functie);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Angajat(
                            rs.getString("nume_angajat"),
                            rs.getString("prenume_angajat"),
                            rs.getString("functie"),
                            rs.getInt("experienta")
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Eroare la căutarea angajaților.");
        }
        return lista;
    }

    public List<Angajat> afisareDupaFunctieSiExperienta(String functie, int experienta) {
        List<Angajat> lista = new ArrayList<>();
        String sql = "SELECT * FROM Angajat WHERE functie = ? AND experienta = ? ORDER BY experienta DESC";

        try (Connection conn = Connect.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, functie);
            pstmt.setInt(2, experienta);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapRowToAngajat(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Eroare la căutarea angajaților.");
        }
        return lista;
    }

    public List<Angajat> afisareDupaFunctieSiExperientaUser(String functie, int experienta) {
        List<Angajat> lista = new ArrayList<>();
        String sql = "SELECT * FROM Angajat WHERE functie = ? AND experienta = ? ORDER BY experienta DESC";

        try (Connection conn = Connect.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, functie);
            pstmt.setInt(2, experienta);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Angajat(
                            rs.getString("nume_angajat"),
                            rs.getString("prenume_angajat"),
                            rs.getString("functie"),
                            rs.getInt("experienta")
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Eroare la căutarea angajaților.");
        }
        return lista;
    }

    private Angajat mapRowToAngajat(ResultSet rs) throws SQLException {
        return new Angajat(
                rs.getInt("id_angajat"),
                rs.getString("nume_angajat"),
                rs.getString("prenume_angajat"),
                rs.getString("functie"),
                rs.getString("telefon"),
                rs.getInt("experienta")
        );
    }
}
