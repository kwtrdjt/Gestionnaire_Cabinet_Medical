package strategy;

public class TarificationAssurance implements StrategieTarification {
    public double calculer(double tarif) {
        return tarif * 0.2;
    }
}
