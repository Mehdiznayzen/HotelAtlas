public class ChambreDouble extends Chambre {

    private boolean vueMer;

    public ChambreDouble(int numero, boolean vueMer) {
        super(numero);
        this .vueMer = vueMer;
    }

    public boolean isVueMer() {
        return vueMer;
    }

    @Override
    public double prixNuit() {
        if(vueMer) {
            return 650;
        }

        return 550;
    }

    @Override
    public String toString() {
        return super.toString() + " | Vue mer : " + (vueMer ? "Oui" : "Non");
    }

}
