// ============================================================
// Fichier : FicheCommandeDAO.java
// Package : dao
// Rôle    : Accès à la table "fiche_commande" dans hospitalpharma
//           inserer / lister / trouver / modifier statut
// ============================================================

package dao;

import database.DBConnection;
import model.FicheCommande;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FicheCommandeDAO {

    private Connection connection;

    // --- Constructeur ---
    public FicheCommandeDAO() {
        this.connection = DBConnection.getConnection();
    }

    // ============================================================
    // MÉTHODE 1 : Insérer une nouvelle fiche de commande
    // ============================================================
    public boolean insererFiche(FicheCommande fiche) {       // (1)

        String sql = "INSERT INTO fiche_commande "
                   + "(date, statue, date_signature, signature_major) "
                   + "VALUES (?, ?, ?, ?)";                  // (2)

        try {
            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, fiche.getDate());                // (3)
            ps.setString(2, fiche.getStatue());              // (4)
            ps.setString(3, fiche.getDateSignature());       // (5)
            ps.setString(4, fiche.getSignatureMajor());      // (6)

            int lignes = ps.executeUpdate();                 // (7)

            if (lignes > 0) {
                System.out.println("✅ Fiche insérée — date : " + fiche.getDate());
                return true;
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur insertion fiche : " + e.getMessage());
        }

        return false;
    }

    // ============================================================
    // MÉTHODE 2 : Lister toutes les fiches
    // ============================================================
    public List<FicheCommande> listerFiches() {              // (8)

        List<FicheCommande> liste = new ArrayList<>();       // (9)

        String sql = "SELECT * FROM fiche_commande";         // (10)

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {                              // (11)
                FicheCommande fiche = new FicheCommande(
                    rs.getInt("id_fiche"),
                    rs.getString("date"),
                    rs.getString("statue"),
                    rs.getString("date_signature"),
                    rs.getString("signature_major")
                );
                liste.add(fiche);                            // (12)
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur liste fiches : " + e.getMessage());
        }

        return liste;                                        // (13)
    }

    // ============================================================
    // MÉTHODE 3 : Trouver une fiche par son id
    // ============================================================
    public FicheCommande trouverParId(int idFiche) {         // (14)

        String sql = "SELECT * FROM fiche_commande WHERE id_fiche = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, idFiche);                           // (15)

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new FicheCommande(
                    rs.getInt("id_fiche"),
                    rs.getString("date"),
                    rs.getString("statue"),
                    rs.getString("date_signature"),
                    rs.getString("signature_major")
                );
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur recherche fiche : " + e.getMessage());
        }

        return null;
    }

    // ============================================================
    // MÉTHODE 4 : Modifier le statut d'une fiche
    // ============================================================
    public boolean modifierStatut(int idFiche, String nouveauStatut) { // (16)

        String sql = "UPDATE fiche_commande SET statue = ? "
                   + "WHERE id_fiche = ?";                   // (17)

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, nouveauStatut);                  // (18)
            ps.setInt(2, idFiche);                           // (19)

            int lignes = ps.executeUpdate();

            if (lignes > 0) {
                System.out.println("✅ Statut modifié → " + nouveauStatut);
                return true;
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur modification statut : " + e.getMessage());
        }

        return false;
    }
}