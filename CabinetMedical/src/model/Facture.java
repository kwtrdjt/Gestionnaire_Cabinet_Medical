package model;

public class Facture {
    private final Patient patient;
    private final String date;
    private final double montant;
    private boolean payee;

    public Facture(Patient patient, String date, double montant) {
        this.patient = patient;
        this.date = date;
        this.montant = montant;
    }

    public void payer() {
        payee = true;
    }

    public String toString() {
        return date + " | " + patient.getNomComplet() + " (ID " + patient.getId() + ") | "
                + montant + " DA | " + (payee ? "payée" : "impayée");
    }
}
