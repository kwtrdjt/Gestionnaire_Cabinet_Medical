package model;

public class Patient {
    private final int id;
    private String nom;
    private String prenom;
    private String dateNaissance;
    private String telephone;
    private String adresse;
    private String email;
    private boolean archive;

    public Patient(int id, String nom, String prenom, String dateNaissance,
                   String telephone, String adresse, String email) {
        this.id = id;
        modifier(nom, prenom, dateNaissance, telephone, adresse, email);
    }

    public void modifier(String nom, String prenom, String dateNaissance,
                         String telephone, String adresse, String email) {
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.telephone = telephone;
        this.adresse = adresse;
        this.email = email;
    }

    /** Recherche par nom, prénom ou téléphone. */
    public boolean correspond(String texte) {
        String t = texte.toLowerCase();
        return (nom + " " + prenom).toLowerCase().contains(t) || telephone.contains(t);
    }

    public void archiver() {
        archive = true;
    }

    public void reactiver() {
        archive = false;
    }

    public boolean isArchive() {
        return archive;
    }

    public int getId() {
        return id;
    }

    public String getNomComplet() {
        return nom + " " + prenom;
    }

    public String toString() {
        return "ID " + id + " | " + getNomComplet() + " | né(e) le " + dateNaissance + " | " + telephone
                + " | " + adresse + " | " + email + (archive ? " | archivé" : "");
    }
}
