package composite;

import java.util.ArrayList;
import java.util.List;

/** Composite : contient des fichiers et d'autres dossiers. */
public class DossierMedical extends ElementDossier {
    private final String nom;
    private final List<ElementDossier> elements = new ArrayList<>();

    public DossierMedical(String nom) {
        this.nom = nom;
    }

    @Override
    public boolean ajouter(ElementDossier e) {
        return elements.add(e);
    }

    @Override
    public List<DossierMedical> dossiers() {
        List<DossierMedical> liste = new ArrayList<>();
        liste.add(this);
        for (ElementDossier e : elements) {
            liste.addAll(e.dossiers());
        }
        return liste;
    }

    @Override
    public String afficher(String marge) {
        String texte = marge + "[Dossier] " + nom + "\n";
        for (ElementDossier e : elements) {
            texte += e.afficher(marge + "    ");
        }
        return texte;
    }

    public String toString() {
        return nom;
    }
}
