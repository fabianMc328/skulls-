public class Lado {
    public final Figura figura;
    public final int altura;
    public final int idCarta;
    public final boolean esArriba;

    public Lado(Figura figura, int altura, int idCarta, boolean esArriba) {
        this.figura = figura;
        this.altura = altura;
        this.idCarta = idCarta;
        this.esArriba = esArriba;
    }
    
    @Override
    public String toString() {
        return "Carta " + idCarta + " (" + (esArriba ? "Arriba" : "Abajo") + ")";
    }
}