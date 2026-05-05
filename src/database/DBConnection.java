// ============================================================
// Fichier : DBConnection.java
// Rôle    : Établir et fournir la connexion à MySQL via JDBC
// Projet  : Gestion de Pharmacie Hospitalière
// ============================================================

package database;                          // (1)

import java.sql.Connection;                // (2)
import java.sql.DriverManager;             // (3)
import java.sql.SQLException;              // (4)

public class DBConnection {               // (5)

    // --- Paramètres de connexion ---
    private static final String URL      = "jdbc:mysql://localhost:3306/hospitalpharma_db"; // (6)
    private static final String USER     = "root";       // (7)
    private static final String PASSWORD = "";           // (8)

    // --- La connexion unique (Singleton) ---
    private static Connection connection = null;         // (9)

    // --- Méthode principale : obtenir la connexion ---
    public static Connection getConnection() {           // (10)

        if (connection == null) {                        // (11)
            try {
                Class.forName("com.mysql.cj.jdbc.Driver"); // (12)

                connection = DriverManager.getConnection( // (13)
                    URL,
                    USER,
                    PASSWORD
                );

                System.out.println("✅ Connexion MySQL réussie !"); // (14)

            } catch (ClassNotFoundException e) {        // (15)
                System.out.println("❌ Driver JDBC introuvable : " + e.getMessage());
            } catch (SQLException e) {                  // (16)
                System.out.println("❌ Erreur SQL : " + e.getMessage());
            }
        }

        return connection;                              // (17)
    }

    // --- Fermer la connexion proprement ---
    public static void closeConnection() {              // (18)
        if (connection != null) {
            try {
                connection.close();
                connection = null;
                System.out.println("🔒 Connexion fermée.");
            } catch (SQLException e) {
                System.out.println("❌ Erreur fermeture : " + e.getMessage());
            }
        }
    }
}