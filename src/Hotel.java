import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

public class Hotel {

    private Map<Integer, Chambre> chambres;
    private List<Reservation> reservations;

    public Hotel() {
        chambres = new HashMap<>();
        reservations = new ArrayList<>();
    }

    public void afficherChambresLibres() {
        System.out.println("\n ====== CHAMBRES LIBRES ======");

        boolean trouve = false;

        for (Chambre chambre : chambres.values()) {
            if(!chambre.isOccupee()) {
                System.out.println(chambre);
                trouve = true;
            }
        }

        if(!trouve) {
            System.out.println("Aucune chambre libre .");
        }
    }

    public void ajouterChambre(Chambre chambre) {
        if(chambres.containsKey(chambre.getNumero())) {
            System.out.println("Cette chambre existe deja .");
            return;
        }

        chambres.put(chambre.getNumero(), chambre);

        System.out.println("Chambre ajoutée avec succes .");
    }

    public void reserverChambre(Client client, int numero, int nombreNuits) throws ReservationException {
        Chambre chambre = chambres.get(numero);
        if (chambre == null) {
            throw new ReservationException("Chambre inexistante.");
        }

        if (chambre.isOccupee()) {
            throw new ReservationException("Cette chambre est deja occupee.");
        }

        int nombreChambresClient = 0;

        for(Reservation r : reservations) {
            if(r.getClient().equals(client) && r.getChambre().isOccupee()) {
                nombreChambresClient++;
            }
        }

        if(nombreChambresClient >= 2) {
            throw new ReservationException("Un client ne peut pas avoir 2 chambres .");
        }

        Reservation reservation = new Reservation(client, chambre, nombreNuits);

        reservations.add(reservation);

        chambre.setOccupee(true);

        System.out.println("Réservation effectuée !");
        System.out.println(reservation);

    }

    public void libererChambre(int numero) throws ReservationException {
        Chambre chambre = chambres.get(numero);

        if(chambre == null) {
            throw new ReservationException("Chambre inexistante .");
        }

        if(!chambre.isOccupee()) {
            throw new ReservationException("Cette chambre est déjà libre .");
        }

        chambre.setOccupee(false);
        System.out.println("Chambre libérée avec succes .");
    }

    public void afficherReservationsClient(String cin) {
        boolean trouve = false;

        for(Reservation r : reservations) {
            if(r.getClient().getCIN().equalsIgnoreCase(cin)) {
                System.out.println(r);
                trouve = true;
            }
        }

        if(!trouve) {
            System.out.println("Aucune reservations pour ce client .");
        }
    }

    public double chiffresAffaires() {
        double total = 0;

        for(Reservation r : reservations) {
            total += r.montant();
        }

        return total;
    }

    public double tauxOccupation() {

        if(chambres.isEmpty()) {
            return 0;
        }

        int occupees = 0;

        for(Chambre chambre : chambres.values()) {
            if(chambre.isOccupee()) {
                occupees++;
            }
        }

        return (occupees * 100.0) / chambres.size();
    }

}
