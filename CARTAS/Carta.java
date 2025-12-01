public class Carta {
    public final int id;
    public final Lado arriba;
    public final Lado abajo;

    public Carta(int id, String texto) {
        this.id = id;
        if (texto == null || texto.length() < 2) texto = "VV";
        
      
        int hArriba = (id <= 1) ? 6 : (id <= 4) ? 4 : 2;
        int hAbajo = (id <= 1) ? 5 : (id <= 4) ? 3 : 1;

        Figura fArriba = Figura.leer(String.valueOf(texto.charAt(0)));
        Figura fAbajo = Figura.leer(String.valueOf(texto.charAt(1)));

        this.arriba = new Lado(fArriba, hArriba, id, true);
        this.abajo = new Lado(fAbajo, hAbajo, id, false);
    }

    public boolean tiene(Figura f) {
        return arriba.figura == f || abajo.figura == f;
    }
}