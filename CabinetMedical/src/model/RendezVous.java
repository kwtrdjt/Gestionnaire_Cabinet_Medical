package model;

public class RendezVous {
    private final int id;
    private final Patient patient;
    private final String motif;
    private String date;
    private int heure;

    public RendezVous(int id, Patient patient, String date, int heure, String motif) {
        this.id = id;
        this.patient = patient;
        this.motif = motif;
        reporter(date, heure);
    }

    public void reporter(String date, int heure) {
        this.date = date;
        this.heure = heure;
    }

    public int getId() {
        return id;
    }

    public Patient getPatient() {
        return patient;
    }

    public String getDate() {
        return date;
    }

    public int getHeure() {
        return heure;
    }

    public String getMotif() {
        return motif;
    }

    public String toString() {
        return "RDV " + id + " | " + date + " à " + heure + "h | " + patient.getNomComplet()
                + " (ID " + patient.getId() + ") | " + motif;
    }
}
