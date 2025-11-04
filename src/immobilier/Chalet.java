package immobilier;

public class Chalet  extends Maison {
    private boolean electricite;
    private boolean accesLac;

    public Chalet(int nbrePieces, double superficieTerrain, String noAdresse, String nomRue, double prixVente, boolean electricite, boolean accesLac) {
        super(nbrePieces, superficieTerrain, noAdresse, nomRue, prixVente);
        this.electricite = electricite;
        this.accesLac = accesLac;
    }

    public boolean getElectricite() {
        return electricite;
    }

    public void setElectricite(boolean electricite) {
        this.electricite = electricite;
    }

    public boolean getAccesLac() {
        return accesLac;
    }

    public void setAccesLac(boolean accesLac) {
        this.accesLac = accesLac;
    }

    @Override
    public double valeur() {
        double valeur;

        valeur = 0.75 * (45000 * getPieces() + 4 * getSuperficie());

        if (getElectricite()) {
            valeur = valeur * 1.1;
        }
        if (getElectricite()) {
            valeur = valeur + 15000;
        }

        return valeur;
    }
}
