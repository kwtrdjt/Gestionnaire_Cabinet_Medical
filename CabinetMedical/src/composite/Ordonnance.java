package composite;

import java.util.List;

/** Fichier (feuille). */
public class Ordonnance extends ElementDossier {
    private final String date;
    private final List<String> medicaments;

    public Ordonnance(String date, List<String> medicaments) {
        this.date = date;
        this.medicaments = medicaments;
    }

    @Override
    public String afficher(String marge) {
        String texte = marge + "Ordonnance du " + date + "\n";
        for (String m : medicaments) {
            texte += marge + "  - " + m.trim() + "\n";
        }
        return texte;
    }
}
