import java.util.Locale;
import java.util.Objects;

public class Client {

    private String nom;
    private String CIN;

    public Client(String nom, String CIN) {
        if(nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Nom invalide .");
        }

        if(CIN == null || CIN.trim().isEmpty()) {
            throw new IllegalArgumentException("CIN invalide .");
        }

        this.nom = nom;
        this.CIN = CIN;
    }

    public String getNom() {
        return nom;
    }
    public String getCIN() {
        return CIN;
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj) {
            return true;
        }

        if(!(obj instanceof Client)) {
            return false;
        }

        Client autre = (Client) obj;

        return CIN.equalsIgnoreCase(autre.CIN);
    }

    @Override
    public int hashCode() {
        return Objects.hash(CIN.toUpperCase());
    }

    @Override
    public String toString() {
        return "Nom : " + nom + " | CIN : " + CIN;
    }

}
