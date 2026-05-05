package main;

import database.DBConnection;
import dao.StockBridge;

public class Main {
    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("  TEST : Communication Java <-> C++");
        System.out.println("======================================");

        // TEST 1 : Vérifier stock suffisant
        System.out.println("\n--- Test 1 : Stock suffisant ---");
        boolean ok1 = StockBridge.verifierStock("Paracetamol", 50);
        System.out.println("Resultat Java : " + (ok1 ? "[OK]" : "[INSUFFISANT]"));

        // TEST 2 : Vérifier stock insuffisant
        System.out.println("\n--- Test 2 : Stock insuffisant ---");
        boolean ok2 = StockBridge.verifierStock("Amoxicilline", 200);
        System.out.println("Resultat Java : " + (ok2 ? "[OK]" : "[INSUFFISANT]"));

        // TEST 3 : Ajouter quantité
        System.out.println("\n--- Test 3 : Ajout quantite ---");
        boolean ok3 = StockBridge.ajouterQuantite("Ibuprofene", 30);
        System.out.println("Resultat Java : " + (ok3 ? "[OK]" : "[ECHEC]"));

        // TEST 4 : Retirer quantité
        System.out.println("\n--- Test 4 : Retrait quantite ---");
        boolean ok4 = StockBridge.retirerQuantite("Paracetamol", 20);
        System.out.println("Resultat Java : " + (ok4 ? "[OK]" : "[INSUFFISANT]"));

        DBConnection.closeConnection();
    }
}