// ============================================================
// Fichier : FicheCommande.java
// Package : model
// Rôle    : Représente une fiche de commande
//           Correspond à la table "fiche_commande" dans MySQL
// Colonnes : id_fiche | date | statue | date_signature | signature_major
// ============================================================

package model;

public class FicheCommande {

    // --- Attributs — correspondent exactement aux colonnes MySQL ---
    private int    idFiche;           // colonne : id_fiche
    private String date;              // colonne : date
    private String statue;            // colonne : statue
    private String dateSignature;     // colonne : date_signature
    private String signatureMajor;    // colonne : signature_major

    // --- Constructeur vide ---
    public FicheCommande() {
    }

    // --- Constructeur complet (quand on lit depuis la BDD) ---
    public FicheCommande(int idFiche, String date, String statue,
                         String dateSignature, String signatureMajor) {
        this.idFiche        = idFiche;
        this.date           = date;
        this.statue         = statue;
        this.dateSignature  = dateSignature;
        this.signatureMajor = signatureMajor;
    }

    // --- Constructeur sans id (quand on crée une nouvelle fiche) ---
    public FicheCommande(String date, String statue,
                         String dateSignature, String signatureMajor) {
        this.date           = date;
        this.statue         = statue;
        this.dateSignature  = dateSignature;
        this.signatureMajor = signatureMajor;
    }

    // ============================================================
    // GETTERS
    // ============================================================

    public int getIdFiche() {
        return idFiche;
    }

    public String getDate() {
        return date;
    }

    public String getStatue() {
        return statue;
    }

    public String getDateSignature() {
        return dateSignature;
    }

    public String getSignatureMajor() {
        return signatureMajor;
    }

    // ============================================================
    // SETTERS
    // ============================================================

    public void setIdFiche(int idFiche) {
        this.idFiche = idFiche;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setStatue(String statue) {
        this.statue = statue;
    }

    public void setDateSignature(String dateSignature) {
        this.dateSignature = dateSignature;
    }

    public void setSignatureMajor(String signatureMajor) {
        this.signatureMajor = signatureMajor;
    }

    // ============================================================
    // toString — pour afficher dans la console
    // ============================================================

    @Override
    public String toString() {
        return "FicheCommande{" +
               "idFiche="          + idFiche        +
               ", date='"          + date           + '\'' +
               ", statue='"        + statue         + '\'' +
               ", dateSignature='" + dateSignature  + '\'' +
               ", signatureMajor='"+ signatureMajor + '\'' +
               '}';
    }
}