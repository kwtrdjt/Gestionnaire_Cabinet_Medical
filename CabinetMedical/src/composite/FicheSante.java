package composite;

import java.util.ArrayList;
import java.util.List;

/** Fichier (feuille). */
public class FicheSante extends ElementDossier {
    private final String groupeSanguin;
    private final List<String> allergies = new ArrayList<>();
    private final List<String> antecedents = new ArrayList<>();

    public FicheSante(String groupeSanguin) {
        this.groupeSanguin = groupeSanguin;
    }

    public void ajouterAllergie(String allergie) {
        allergies.add(allergie);
    }

    public void ajouterAntecedent(String antecedent) {
        antecedents.add(antecedent);
    }

    public List<String> getAllergies() {
        return allergies;
    }

    @Override
    public String afficher(String marge) {
        return marge + "Fiche santé\n"
                + marge + "  Groupe sanguin : " + groupeSanguin + "\n"
                + marge + "  Allergies : " + String.join(", ", allergies) + "\n"
                + marge + "  Antécédents : " + String.join(", ", antecedents) + "\n";
    }
}
