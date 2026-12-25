
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Hotel hotel = new Hotel();

        // Initialisation des chambres
        hotel.ajouterChambre(new ChambreSimple(101));
        hotel.ajouterChambre(new ChambreSimple(102));

        hotel.ajouterChambre(new ChambreDouble(201, false));
        hotel.ajouterChambre(new ChambreDouble(202, true));

        hotel.ajouterChambre(new Suite(301, 2));

        int choix = -1;

        do {

            System.out.println("\n===== HOTEL ATLAS =====");
            System.out.println("1. Afficher les chambres libres");
            System.out.println("2. Reserver une chambre");
            System.out.println("3. Liberer une chambre");
            System.out.println("4. Reservations d'un client");
            System.out.println("5. Chiffre d'affaires et taux d'occupation");
            System.out.println("6. Enregistrer les reservations");
            System.out.println("0. Quitter");

            try {

                System.out.print("Votre choix : ");
                choix = Integer.parseInt(sc.nextLine());

                switch (choix) {

                    case 1:
                        hotel.afficherChambresLibres();
                        break;

                    case 2:
                        System.out.print("Nom du client : ");
                        String nom = sc.nextLine();

                        System.out.print("CIN : ");
                        String cin = sc.nextLine();

                        System.out.print("Numero de chambre : ");
                        int numero = Integer.parseInt(sc.nextLine());

                        System.out.print("Nombre de nuits : ");
                        int nuits = Integer.parseInt(sc.nextLine());

                        Client client = new Client(nom, cin);

                        hotel.reserverChambre(client, numero, nuits);
                        break;

                    case 3:
                        System.out.print("Numero de chambre : ");
                        int num = Integer.parseInt(sc.nextLine());

                        hotel.libererChambre(num);
                        break;

                    case 4:
                        System.out.print("CIN du client : ");
                        String rechercheCin = sc.nextLine();

                        hotel.afficherReservationsClient(rechercheCin);
                        break;

                    case 5:
                        System.out.println("Chiffre d'affaires : " + hotel.chiffresAffaires() + " MAD");

                        System.out.println("Taux d'occupation : " + hotel.tauxOccupation() + " %");
                        break;

                    case 6:
                        System.out.println("Enregistrement a implementer dans l'etape fichier.");
                        break;

                    case 0:
                        System.out.println("Au revoir !");
                        break;

                    default:
                        System.out.println("Choix invalide.");
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Erreur : veuillez saisir un nombre valide."
                );

            } catch (ReservationException e) {

                System.out.println("Erreur : " + e.getMessage());

            } catch (IllegalArgumentException e) {

                System.out.println("Erreur : " + e.getMessage());
            }

        } while (choix != 0);

        sc.close();
    }
}
