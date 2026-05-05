package dao;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class StockBridge {

    private static final String CHEMIN_EXE =
        "C:\\Users\\Admin1\\Desktop\\StockPharmacie\\stock.exe";

    private static String lancerCommande(String commande,
                                          String nomMed,
                                          int quantite) {
        StringBuilder resultat = new StringBuilder();

        try {
            ProcessBuilder pb = new ProcessBuilder(
                CHEMIN_EXE,
                commande,
                nomMed,
                String.valueOf(quantite)
            );

            pb.redirectErrorStream(true);
            Process process = pb.start();

            BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getInputStream())
            );

            String ligne;
            while ((ligne = reader.readLine()) != null) {
                resultat.append(ligne).append("\n");
            }

            process.waitFor();

        } catch (IOException e) {
            return "ERREUR_IO: " + e.getMessage();
        } catch (InterruptedException e) {
            return "ERREUR_INTERRUPTED: " + e.getMessage();
        }

        return resultat.toString();
    }

    public static boolean verifierStock(String nomMedicament,
                                         int quantiteRequise) {
        System.out.println("[Java->C++] Verification : "
                           + nomMedicament + " x" + quantiteRequise);

        String sortie = lancerCommande("verifier", nomMedicament, quantiteRequise);

        System.out.println("[C++->Java] Reponse :\n" + sortie);

        return sortie.contains("RESULTAT:OK");
    }

    public static boolean ajouterQuantite(String nomMedicament,
                                           int quantiteAjout) {
        System.out.println("[Java->C++] Ajout : "
                           + nomMedicament + " +" + quantiteAjout);

        String sortie = lancerCommande("ajouter", nomMedicament, quantiteAjout);

        System.out.println("[C++->Java] Reponse :\n" + sortie);

        return sortie.contains("RESULTAT:OK");
    }

    public static boolean retirerQuantite(String nomMedicament,
                                           int quantiteRetrait) {
        System.out.println("[Java->C++] Retrait : "
                           + nomMedicament + " -" + quantiteRetrait);

        String sortie = lancerCommande("retirer", nomMedicament, quantiteRetrait);

        System.out.println("[C++->Java] Reponse :\n" + sortie);

        return sortie.contains("RESULTAT:OK");
    }
}