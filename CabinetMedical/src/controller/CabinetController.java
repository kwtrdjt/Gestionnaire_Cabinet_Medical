package controller;

import composite.DossierMedical;
import composite.Ordonnance;
import model.*;
import strategy.TarificationAssurance;
import strategy.TarificationSociale;
import strategy.TarificationStandard;
import view.ConsoleView;

import java.util.Arrays;
import java.util.List;

public class CabinetController {
    private final GestionnaireCabinet gestion = GestionnaireCabinet.getInstance();
    private final ConsoleView view;

    public CabinetController(ConsoleView view) {
        this.view = view;
        gestion.addObserver(view);
    }

    public void ajouterPatient() {
        gestion.ajouterPatient(view.lireString("Nom"), view.lireString("Prénom"),
                view.lireDate("Date de naissance"), view.lireString("Téléphone"),
                view.lireString("Adresse"), view.lireString("Email"), view.lireString("Groupe sanguin"));
    }

    public void rechercherPatients() {
        view.afficherListe(gestion.rechercherPatients(view.lireString("Nom ou téléphone (vide = tous)")));
    }

    public void modifierPatient() {
        Patient p = choisirPatient();
        if (p != null) {
            gestion.modifierPatient(p, view.lireString("Nom"), view.lireString("Prénom"),
                    view.lireDate("Date de naissance"), view.lireString("Téléphone"),
                    view.lireString("Adresse"), view.lireString("Email"));
        }
    }

    public void archiverPatient() {
        Patient p = choisirPatient();
        if (p != null) {
            gestion.archiverOuReactiver(p);
        }
    }

    public void completerFiche() {
        Patient p = choisirPatient();
        if (p == null) {
            return;
        }
        if (view.lireInt("1 allergie, 2 antécédent") == 1) {
            gestion.ajouterAllergie(p, view.lireString("Allergie"));
        } else {
            gestion.ajouterAntecedent(p, view.lireString("Antécédent"));
        }
    }

    public void nouveauDossier() {
        Patient p = choisirPatient();
        if (p != null) {
            DossierMedical parent = choisirDossier(p);
            gestion.ajouterElement(parent, new DossierMedical(view.lireString("Nom du dossier")));
        }
    }

    public void ajouterOrdonnance() {
        Patient p = choisirPatient();
        if (p == null) {
            return;
        }
        view.afficherMessage("Allergies : " + String.join(", ", gestion.getFiche(p).getAllergies()));
        DossierMedical parent = choisirDossier(p);
        gestion.ajouterElement(parent, new Ordonnance(view.lireDate("Date"),
                Arrays.asList(view.lireString("Médicaments (séparés par des virgules)").split(","))));
    }

    public void afficherDossier() {
        Patient p = choisirPatient();
        if (p != null) {
            view.afficherDossier(p);
        }
    }

    public void prendreRendezVous() {
        Patient p = choisirPatient();
        if (p != null && !gestion.prendreRendezVous(p, view.lireDate("Date"),
                view.lireInt("Heure"), view.lireString("Motif"))) {
            view.afficherMessage("Refusé : patient archivé, cabinet fermé ou créneau pris.");
        }
    }

    public void afficherRendezVous() {
        view.afficherRendezVous();
    }

    public void annulerRendezVous() {
        RendezVous r = view.choisir(gestion.getRendezVous());
        if (r != null) {
            gestion.annulerRendezVous(r);
        }
    }

    public void reporterRendezVous() {
        RendezVous r = view.choisir(gestion.getRendezVous());
        if (r != null && !gestion.reporterRendezVous(r, view.lireDate("Nouvelle date"), view.lireInt("Heure"))) {
            view.afficherMessage("Refusé : cabinet fermé ou créneau pris.");
        }
    }

    public void enregistrerConsultation() {
        RendezVous r = view.choisir(gestion.getRendezVous());
        if (r != null) {
            gestion.enregistrerConsultation(r, view.lireString("Diagnostic"), view.lireString("Notes"));
        }
    }

    public void creerFacture() {
        Patient p = choisirPatient();
        if (p != null) {
            gestion.creerFacture(p, view.lireDate("Date"));
        }
    }

    public void payerFacture() {
        Facture f = view.choisir(gestion.getFactures());
        if (f != null) {
            gestion.payerFacture(f);
        }
    }

    public void afficherFactures() {
        view.afficherFactures();
    }

    public void choisirStrategie() {
        int choix = view.lireInt("Tarif (1 standard, 2 assurance, 3 social)");
        if (choix == 1) {
            gestion.setStrategie(new TarificationStandard());
        } else if (choix == 2) {
            gestion.setStrategie(new TarificationAssurance());
        } else if (choix == 3) {
            gestion.setStrategie(new TarificationSociale());
        } else {
            view.afficherMessage("Choix invalide.");
        }
    }

    public void parametres() {
        int choix = view.lireInt("1 horaires, 2 tarif, 3 jour de fermeture");
        if (choix == 1) {
            if (!gestion.setHoraires(view.lireInt("Ouverture"), view.lireInt("Fermeture"))) {
                view.afficherMessage("Horaires invalides.");
            }
        } else if (choix == 2) {
            gestion.setTarif(view.lireInt("Tarif"));
        } else if (choix == 3) {
            gestion.ajouterJourFermeture(view.lireDate("Date"));
        }
    }

    /** Par ID : deux patients de même nom ne sont pas confondus. */
    private Patient choisirPatient() {
        List<Patient> trouves = gestion.rechercherPatients(view.lireString("Nom ou téléphone (vide = tous)"));
        view.afficherListe(trouves);
        return trouves.isEmpty() ? null : gestion.trouverPatient(view.lireInt("ID du patient"));
    }

    private DossierMedical choisirDossier(Patient p) {
        DossierMedical choisi = view.choisir(gestion.getDossier(p).dossiers());
        return choisi == null ? gestion.getDossier(p) : choisi;
    }
}
