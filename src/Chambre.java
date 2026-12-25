public abstract class Chambre {

    private int numero;
    private boolean occupee;

    // Construteur
    public Chambre(int numero) {
        if(numero <= 0) {
            throw new IllegalArgumentException("Le numéro doit etre positif .");
        }
        this.numero = numero;
        this.occupee = false;
    }

    // GETTERS and SETTERS
    public int getNumero() {
        return numero;
    }
    public boolean isOccupee() {
        return occupee;
    }

    public void setOccupee(boolean occupee) {
        this.occupee = occupee;
    }

    abstract double prixNuit();

    @Override
    public String toString() {
        return "Chambre numero " + numero
                + " | Prix : " + prixNuit() + " MAD"
                + " | Etat : " + (occupee ? "Occupée" : "Libre");
    }
}
