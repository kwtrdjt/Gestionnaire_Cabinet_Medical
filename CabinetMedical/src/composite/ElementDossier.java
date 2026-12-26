package composite;

import java.util.ArrayList;
import java.util.List;

/** Composite : composant commun aux dossiers et aux fichiers. */
public abstract class ElementDossier {
    /** true pour un dossier, false pour un fichier. */
    public boolean ajouter(ElementDossier e) {
        return false;
    }

    public List<DossierMedical> dossiers() {
        return new ArrayList<>();
    }

    /** Chaque dossier et chaque fichier sait s'afficher. */
    public abstract String afficher(String marge);
}
