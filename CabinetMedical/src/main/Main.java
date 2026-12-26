package main;

import controller.CabinetController;
import view.ConsoleView;

public class Main {
    public static void main(String[] args) {
        ConsoleView view = new ConsoleView();
        CabinetController controller = new CabinetController(view);

        while (true) {
            view.afficherMenu();
            switch (view.lireInt("Votre choix")) {
                case 1 -> controller.ajouterPatient();
                case 2 -> controller.rechercherPatients();
                case 3 -> controller.modifierPatient();
                case 4 -> controller.archiverPatient();
                case 5 -> controller.completerFiche();
                case 6 -> controller.nouveauDossier();
                case 7 -> controller.ajouterOrdonnance();
                case 8 -> controller.afficherDossier();
                case 9 -> controller.prendreRendezVous();
                case 10 -> controller.afficherRendezVous();
                case 11 -> controller.annulerRendezVous();
                case 12 -> controller.reporterRendezVous();
                case 13 -> controller.enregistrerConsultation();
                case 14 -> controller.creerFacture();
                case 15 -> controller.payerFacture();
                case 16 -> controller.afficherFactures();
                case 17 -> controller.choisirStrategie();
                case 18 -> controller.parametres();
                case 0 -> {
                    return;
                }
                default -> view.afficherMessage("Choix invalide.");
            }
        }
    }
}
