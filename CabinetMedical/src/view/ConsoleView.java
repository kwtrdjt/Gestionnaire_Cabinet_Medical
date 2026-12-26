package view;

import model.GestionnaireCabinet;
import model.Patient;
import observer.Observer;

import java.util.List;
import java.util.Scanner;

public class ConsoleView implements Observer {
    private final GestionnaireCabinet gestion = GestionnaireCabinet.getInstance();
    private final Scanner sc = new Scanner(System.in);

    public void afficherMenu() {
        System.out.println("\n===== CABINET MEDICAL =====");
        System.out.println("1. Ajouter un patient          10. Afficher les rendez-vous");
        System.out.println("2. Rechercher des patients     11. Annuler un rendez-vous");
        System.out.println("3. Modifier un patient         12. Reporter un rendez-vous");
        System.out.println("4. Archiver / Réactiver        13. Enregistrer une consultation");
        System.out.println("5. Allergie / Antécédent       14. Créer une facture");
        System.out.println("6. Nouveau dossier             15. Payer une facture");
        System.out.println("7. Ajouter une ordonnance      16. Afficher les factures");
        System.out.println("8. Afficher un dossier         17. Type de tarif");
        System.out.println("9. Prendre un rendez-vous      18. Paramètres");
        System.out.println("0. Quitter");
    }

    public String lireString(String invite) {
        System.out.print(invite + " : ");
        return sc.hasNextLine() ? sc.nextLine() : "0";
    }

    public int lireInt(String invite) {
        String texte = lireString(invite);
        while (!texte.matches("\\d{1,4}")) {
            texte = lireString(invite);
        }
        return Integer.parseInt(texte);
    }

    public String lireDate(String invite) {
        String date = lireString(invite + " (jj/mm/aaaa)");
        while (!date.matches("\\d{2}/\\d{2}/\\d{4}") && !date.equals("0")) {
            date = lireString(invite + " (jj/mm/aaaa)");
        }
        return date;
    }

    public void afficherMessage(String msg) {
        System.out.println(msg);
    }

    // ---------- Affichage : la vue lit les données du modèle ----------

    public void afficherListe(List<?> liste) {
        if (liste.isEmpty()) {
            afficherMessage("Aucun résultat.");
        }
        for (Object o : liste) {
            afficherMessage(o.toString());
        }
    }

    /** Choix par numéro ; null si la liste est vide ou le numéro invalide. */
    public <T> T choisir(List<T> liste) {
        if (liste.isEmpty()) {
            afficherMessage("Aucun résultat.");
            return null;
        }
        for (int i = 0; i < liste.size(); i++) {
            afficherMessage((i + 1) + ". " + liste.get(i));
        }
        int choix = lireInt("Numéro");
        return choix >= 1 && choix <= liste.size() ? liste.get(choix - 1) : null;
    }

    public void afficherDossier(Patient p) {
        afficherMessage(gestion.getDossier(p).afficher(""));
    }

    public void afficherPatients() {
        afficherMessage("\n--- Patients et dossiers ---");
        for (Patient p : gestion.getPatients()) {
            afficherMessage(p.toString());
            afficherDossier(p);
        }
    }

    public void afficherRendezVous() {
        afficherMessage("--- Rendez-vous ---");
        afficherListe(gestion.getRendezVous());
    }

    public void afficherFactures() {
        afficherMessage("--- Factures ---");
        afficherListe(gestion.getFactures());
    }

    public void afficherParametres() {
        afficherMessage("--- Paramètres ---");
        afficherMessage("Horaires : " + gestion.getOuverture() + "h-" + gestion.getFermeture()
                + "h | Tarif : " + gestion.getTarif() + " DA | Fermé le : "
                + String.join(", ", gestion.getJoursFermeture()));
    }

    /** Observateur : le modèle a changé, la vue relit et réaffiche tout. */
    @Override
    public void actualiser() {
        afficherPatients();
        afficherRendezVous();
        afficherFactures();
        afficherParametres();
    }
}
