package composite;

/** Fichier (feuille). */
public class Consultation extends ElementDossier {
    private final String date;
    private final String motif;
    private final String diagnostic;
    private final String notes;

    public Consultation(String date, String motif, String diagnostic, String notes) {
        this.date = date;
        this.motif = motif;
        this.diagnostic = diagnostic;
        this.notes = notes;
    }

    @Override
    public String afficher(String marge) {
        return marge + "Consultation du " + date + "\n"
                + marge + "  Motif : " + motif + "\n"
                + marge + "  Diagnostic : " + diagnostic + "\n"
                + marge + "  Notes : " + notes + "\n";
    }
}
