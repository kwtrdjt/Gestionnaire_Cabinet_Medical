package model;

import composite.*;
import observer.Observer;
import observer.Subject;
import strategy.StrategieTarification;
import strategy.TarificationStandard;

import java.util.*;

/** Singleton + Subject : toutes les données et toute la logique du cabinet. */
public class GestionnaireCabinet implements Subject {
    private static GestionnaireCabinet instance;

    private final List<Patient> patients = new ArrayList<>();
    private final List<RendezVous> rendezVous = new ArrayList<>();
    private final List<Facture> factures = new ArrayList<>();
    private final List<Observer> observers = new ArrayList<>();
    private final List<String> joursFermeture = new ArrayList<>();
    private final Map<Patient, DossierMedical> dossiers = new HashMap<>();
    private final Map<Patient, FicheSante> fiches = new HashMap<>();
    private StrategieTarification strategie = new TarificationStandard();
    private int ouverture = 8;
    private int fermeture = 17;
    private double tarif = 2000;
    private int dernierIdPatient;
    private int dernierIdRendezVous;

    private GestionnaireCabinet() {
    }

    public static GestionnaireCabinet getInstance() {
        if (instance == null) {
            instance = new GestionnaireCabinet();
        }
        return instance;
    }

    // ---------- Observer ----------

    public void addObserver(Observer o) {
        observers.add(o);
    }

    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    public void notifyObserver() {
        for (Observer o : observers) {
            o.actualiser();
        }
    }

    // ---------- Patients ----------

    public Patient ajouterPatient(String nom, String prenom, String naissance, String telephone,
                                  String adresse, String email, String groupeSanguin) {
        Patient p = new Patient(++dernierIdPatient, nom, prenom, naissance, telephone, adresse, email);
        FicheSante fiche = new FicheSante(groupeSanguin);
        DossierMedical dossier = new DossierMedical("Dossier de " + p.getNomComplet() + " (ID " + p.getId() + ")");
        dossier.ajouter(fiche);
        patients.add(p);
        dossiers.put(p, dossier);
        fiches.put(p, fiche);
        notifyObserver();
        return p;
    }

    public void modifierPatient(Patient p, String nom, String prenom, String naissance, String telephone,
                                String adresse, String email) {
        p.modifier(nom, prenom, naissance, telephone, adresse, email);
        notifyObserver();
    }

    public void archiverOuReactiver(Patient p) {
        if (p.isArchive()) {
            p.reactiver();
        } else {
            p.archiver();
        }
        notifyObserver();
    }

    public void ajouterAllergie(Patient p, String allergie) {
        fiches.get(p).ajouterAllergie(allergie);
        notifyObserver();
    }

    public void ajouterAntecedent(Patient p, String antecedent) {
        fiches.get(p).ajouterAntecedent(antecedent);
        notifyObserver();
    }

    public List<Patient> getPatients() {
        return patients;
    }

    public List<Patient> rechercherPatients(String texte) {
        List<Patient> trouves = new ArrayList<>();
        for (Patient p : patients) {
            if (p.correspond(texte)) {
                trouves.add(p);
            }
        }
        return trouves;
    }

    public Patient trouverPatient(int id) {
        for (Patient p : patients) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public DossierMedical getDossier(Patient p) {
        return dossiers.get(p);
    }

    public FicheSante getFiche(Patient p) {
        return fiches.get(p);
    }

    // ---------- Rendez-vous ----------

    /** Créneau dans les horaires, hors fermeture et non occupé. */
    private boolean estLibre(String date, int heure) {
        if (heure < ouverture || heure >= fermeture || joursFermeture.contains(date)) {
            return false;
        }
        for (RendezVous r : rendezVous) {
            if (r.getDate().equals(date) && r.getHeure() == heure) {
                return false;
            }
        }
        return true;
    }

    public boolean prendreRendezVous(Patient p, String date, int heure, String motif) {
        if (p.isArchive() || !estLibre(date, heure)) {
            return false;
        }
        rendezVous.add(new RendezVous(++dernierIdRendezVous, p, date, heure, motif));
        notifyObserver();
        return true;
    }

    public void annulerRendezVous(RendezVous r) {
        rendezVous.remove(r);
        notifyObserver();
    }

    public boolean reporterRendezVous(RendezVous r, String date, int heure) {
        if (!estLibre(date, heure)) {
            return false;
        }
        r.reporter(date, heure);
        notifyObserver();
        return true;
    }

    public void enregistrerConsultation(RendezVous r, String diagnostic, String notes) {
        dossiers.get(r.getPatient()).ajouter(new Consultation(r.getDate(), r.getMotif(), diagnostic, notes));
        rendezVous.remove(r);
        notifyObserver();
    }

    public void ajouterElement(DossierMedical dossier, ElementDossier e) {
        dossier.ajouter(e);
        notifyObserver();
    }

    public List<RendezVous> getRendezVous() {
        return rendezVous;
    }

    // ---------- Factures ----------

    public void setStrategie(StrategieTarification strategie) {
        this.strategie = strategie;
    }

    public void creerFacture(Patient p, String date) {
        Facture f = new Facture(p, date, strategie.calculer(tarif));
        factures.add(f);
        notifyObserver();
    }

    public void payerFacture(Facture f) {
        f.payer();
        notifyObserver();
    }

    public List<Facture> getFactures() {
        return factures;
    }

    // ---------- Paramètres ----------

    public int getOuverture() {
        return ouverture;
    }

    public int getFermeture() {
        return fermeture;
    }

    public double getTarif() {
        return tarif;
    }

    public List<String> getJoursFermeture() {
        return joursFermeture;
    }

    public boolean setHoraires(int ouverture, int fermeture) {
        if (ouverture >= fermeture || fermeture > 24) {
            return false;
        }
        this.ouverture = ouverture;
        this.fermeture = fermeture;
        notifyObserver();
        return true;
    }

    public void setTarif(double tarif) {
        this.tarif = tarif;
        notifyObserver();
    }

    public void ajouterJourFermeture(String date) {
        joursFermeture.add(date);
        notifyObserver();
    }
}
