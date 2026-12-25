public class Reservation {
    private static int compteur = 0;

    private int numero;
    private Client client;
    private Chambre chambre;
    private int nombreNuits;

    public Reservation(Client client, Chambre chambre, int nombreNuits) {
        if (nombreNuits <= 0) {
            throw new IllegalArgumentException(
                    "Le nombre de nuits doit etre positif."
            );
        }

        this.numero = ++compteur;
        this.client = client;
        this.chambre = chambre;
        this.nombreNuits = nombreNuits;
    }

    public int getNumero() {
        return numero;
    }
    public Client getClient() {
        return client;
    }
    public Chambre getChambre() {
        return chambre;
    }
    public int getNombreNuits() {
        return nombreNuits;
    }

    public double montant() {
        double total = chambre.prixNuit() * nombreNuits;

        if (nombreNuits >= 7) {
            total = total - (total * 0.10);
        }

        return total;
    }

    @Override
    public String toString() {
        return "Reservation numero : " + numero
                + "\n" + client
                + "\nChambre : " + chambre.getNumero()
                + "\nNombre de nuits : " + nombreNuits
                + "\nMontant : " + montant() + " MAD";
    }
}
