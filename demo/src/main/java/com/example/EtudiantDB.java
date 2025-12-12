package com.example;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EtudiantDB {
    private final String URL = "jdbc:mysql://localhost:3306/java_projet?serverTimezone=UTC";
    private final String USER = "root";
    private final String PSSWD = "";

    private Connection connect() throws SQLException {
    try {
       return DriverManager.getConnection(URL, USER, PSSWD);
    } catch (Exception e) {
        e.printStackTrace();
    }
    return DriverManager.getConnection(URL, USER, PSSWD);
}

    // Ajouter un étudiant
    public void ajouterEtudiant(Etudiant e) {
        String sql = "INSERT INTO etudiants (nom, prenom, note1, note2, note3, note4, moyenne) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = connect();
            PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, e.getNom());
            stmt.setString(2, e.getPrenom());
            stmt.setDouble(3, e.getNote1());
            stmt.setDouble(4, e.getNote2());
            stmt.setDouble(5, e.getNote3());
            stmt.setDouble(6, e.getNote4());
            stmt.setDouble(7, e.getMoyenne());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    
    public List<Etudiant> getAllEtudiants() {
        List<Etudiant> liste = new ArrayList<>();
        String sql = "SELECT * FROM etudiants";
        try (Connection con = connect();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Etudiant e = new Etudiant(
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getDouble("note1"),
                    rs.getDouble("note2"),
                    rs.getDouble("note3"),
                    rs.getDouble("note4")
                );
                e.setId(rs.getInt("id"));
                liste.add(e);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return liste;
    }


    public void modifierEtudiant(Etudiant e) {
        String sql = "UPDATE etudiants SET nom=?, prenom=?, note1=?, note2=?, note3=?, note4=?, moyenne=? WHERE id=?";
        try (Connection con = connect(); PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, e.getNom());
            stmt.setString(2, e.getPrenom());
            stmt.setDouble(3, e.getNote1());
            stmt.setDouble(4, e.getNote2());
            stmt.setDouble(5, e.getNote3());
            stmt.setDouble(6, e.getNote4());
            stmt.setDouble(7, e.getMoyenne());
            stmt.setInt(8, e.getId());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void supprimerEtudiant(int id) {
        String sql = "DELETE FROM etudiants WHERE id=?";
        try (Connection con = connect(); PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
