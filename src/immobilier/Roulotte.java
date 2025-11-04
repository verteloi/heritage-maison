package immobilier;

public class Roulotte extends Maison {
    private int anneeFabrication;

    public Roulotte(int nbrePieces, double superficieTerrain, String noAdresse, String nomRue, double prixVente) {
        super(nbrePieces, superficieTerrain = 0, noAdresse = "", nomRue = "", prixVente);
        this.anneeFabrication = anneeFabrication;
    }

    public int getAnneeFabrication() {
        return anneeFabrication;
    }

    public void setAnneeFabrication(int anneeFabrication) {
        this.anneeFabrication = anneeFabrication;
    }

    public int calculerAge (int anneeFabrication) {
        int age;
        age = 2025 - anneeFabrication;
        return age;
    }

    @Override
    public double valeur() {
        double valeur;

        valeur = 0.75 * (45000 * getPieces());

        if (getAnneeFabrication() < 10) {
            valeur = valeur * 1;
        } else if (getAnneeFabrication() > 10 || getAnneeFabrication() < 19 ) {
            valeur = valeur * 0.6;
        } else {
            valeur = valeur * 0.5;
        }

        return valeur;
    }
}
