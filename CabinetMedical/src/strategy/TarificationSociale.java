package strategy;

public class TarificationSociale implements StrategieTarification {
    public double calculer(double tarif) {
        return tarif * 0.5;
    }
}
