public class ChambreSimple extends Chambre {

    public ChambreSimple(int numero) {
        super(numero);
    }

    @Override
    public double prixNuit() {
        return 350;
    }
}
