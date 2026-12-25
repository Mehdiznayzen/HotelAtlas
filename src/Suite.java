public class Suite extends Chambre {

    private int pieceSupplementaire;

    public Suite(int numero, int pieceSupplementaire) {
        super(numero);
        if(pieceSupplementaire <= 0) {
            throw new IllegalArgumentException("Nombre de pieces invalide .");
        }
        this.pieceSupplementaire = pieceSupplementaire;
    }

    public int getPieceSupplementaire() {
        return pieceSupplementaire;
    }

    @Override
    public double prixNuit() {
        return 900 + (pieceSupplementaire * 250);
    }

}
