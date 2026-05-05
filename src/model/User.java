// ============================================================
// Fichier : User.java
// Package : model
// Rôle    : Représente un utilisateur de la table "user"
//           dans la base hospitalpharma
// Colonnes : id_user | nom | prenom | email | password
// ============================================================

package model;

public class User {

    // --- Attributs — correspondent exactement aux colonnes MySQL ---
    private int    idUser;       // colonne : id_user
    private String nom;          // colonne : nom
    private String prenom;       // colonne : prenom
    private String email;        // colonne : email
    private String password;     // colonne : password

    // --- Constructeur vide ---
    public User() {
    }

    // --- Constructeur complet (quand on lit depuis la BDD) ---
    public User(int idUser, String nom, String prenom,
                String email, String password) {
        this.idUser   = idUser;
        this.nom      = nom;
        this.prenom   = prenom;
        this.email    = email;
        this.password = password;
    }

    // --- Constructeur sans id (quand on crée un nouvel utilisateur) ---
    public User(String nom, String prenom,
                String email, String password) {
        this.nom      = nom;
        this.prenom   = prenom;
        this.email    = email;
        this.password = password;
    }

    // ============================================================
    // GETTERS
    // ============================================================

    public int getIdUser() {
        return idUser;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    // ============================================================
    // SETTERS
    // ============================================================

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // ============================================================
    // toString — pour afficher dans la console
    // ============================================================

    @Override
    public String toString() {
        return "User{" +
               "idUser="    + idUser   +
               ", nom='"    + nom      + '\'' +
               ", prenom='" + prenom   + '\'' +
               ", email='"  + email    + '\'' +
               '}';
        // ⚠️ on n'affiche PAS le password pour la sécurité
    }
}