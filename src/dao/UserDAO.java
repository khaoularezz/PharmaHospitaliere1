// ============================================================
// Fichier : UserDAO.java
// Package : dao
// Rôle    : Accès à la table "user" dans hospitalpharma
//           insert / login / recherche
// ============================================================

package dao;

import database.DBConnection;        // (1)
import model.User;                   // (2)

import java.sql.Connection;          // (3)
import java.sql.PreparedStatement;   // (4)
import java.sql.ResultSet;           // (5)
import java.sql.SQLException;        // (6)

public class UserDAO {               // (7)

    // --- l'objet connexion ---
    private Connection connection;   // (8)

    // --- Constructeur ---
    public UserDAO() {               // (9)
        this.connection = DBConnection.getConnection();
    }

    // ============================================================
    // MÉTHODE 1 : Insérer un nouvel utilisateur
    // ============================================================
    public boolean insererUser(User user) {          // (10)

        String sql = "INSERT INTO user (nom, prenom, email, password) "
                   + "VALUES (?, ?, ?, ?)";          // (11)

        try {
            PreparedStatement ps = connection.prepareStatement(sql); // (12)

            ps.setString(1, user.getNom());          // (13)
            ps.setString(2, user.getPrenom());       // (14)
            ps.setString(3, user.getEmail());        // (15)
            ps.setString(4, user.getPassword());     // (16)

            int lignesAffectees = ps.executeUpdate(); // (17)

            if (lignesAffectees > 0) {
                System.out.println("✅ Utilisateur inséré : " + user.getNom());
                return true;                         // (18)
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur insertion : " + e.getMessage()); // (19)
        }

        return false;                                // (20)
    }

    // ============================================================
    // MÉTHODE 2 : Login — vérifier email + password
    // ============================================================
    public User login(String email, String password) { // (21)

        String sql = "SELECT * FROM user WHERE email = ? AND password = ?"; // (22)

        try {
            PreparedStatement ps = connection.prepareStatement(sql); // (23)

            ps.setString(1, email);                  // (24)
            ps.setString(2, password);               // (25)

            ResultSet rs = ps.executeQuery();        // (26)

            if (rs.next()) {                         // (27)

                User user = new User(                // (28)
                    rs.getInt("id_user"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("email"),
                    rs.getString("password")
                );

                System.out.println("✅ Login réussi : " + user.getNom());
                return user;                         // (29)
            } else {
                System.out.println("❌ Email ou password incorrect.");
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur login : " + e.getMessage()); // (30)
        }

        return null;                                 // (31)
    }

    // ============================================================
    // MÉTHODE 3 : Trouver un utilisateur par email
    // ============================================================
    public User trouverParEmail(String email) {      // (32)

        String sql = "SELECT * FROM user WHERE email = ?"; // (33)

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new User(
                    rs.getInt("id_user"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("email"),
                    rs.getString("password")
                );
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur recherche : " + e.getMessage());
        }

        return null;                                 // (34)
    }
}