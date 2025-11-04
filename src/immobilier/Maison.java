package immobilier;

public class Maison {

    private int nbrePieces;
    private double superficieTerrain;
    private String noAdresse;
    private String nomRue;
    private double prixVente;

    public Maison(int nbrePieces, double superficieTerrain, String noAdresse, String nomRue, double prixVente) {
        this.nbrePieces = nbrePieces;
        this.superficieTerrain = superficieTerrain;
        this.noAdresse = noAdresse;
        this.nomRue = nomRue;
        this.prixVente = prixVente;
    }

    public int getPieces() {
        return nbrePieces;
    }

    public void ajouterPieces(int nbreSupPieces) {
        nbrePieces = nbrePieces + nbreSupPieces;
    }

    public double getSuperficie() {
        return superficieTerrain;
    }

    public void setSuperficie(double superficieTerrain) {
        this.superficieTerrain = superficieTerrain;
    }

    public String getAdresse() {
        return noAdresse;
    }

    public String getRue() {
        return nomRue;
    }

    public double getPrixVente() {
        return prixVente;
    }

    public void setPrixVente(double prixVente) {
        this.prixVente = prixVente;
    }

    public double valeur() {
        return 45000 * nbrePieces + 4 * superficieTerrain;
    }

    public boolean meilleureAffaire(Maison autreConsrtuction) {
        if (autreConsrtuction == null) {
            throw new IllegalArgumentException("Impossible de comparer avec null");
        }

        if (autreConsrtuction.getClass() != this.getClass()) {
            throw new IllegalArgumentException(autreConsrtuction.getClass() + " ne peut se comparer à " + this.getClass());
        }

        return (valeur() - prixVente) > (autreConsrtuction.valeur() - autreConsrtuction.prixVente);
    }
}








