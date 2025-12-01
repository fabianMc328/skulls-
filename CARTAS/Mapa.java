public class Mapa {
    // Lista de vecinos por ID de carta
    private static final int[][] VECINOS = {
        {0,1}, {2,3}, {3,4}, {5,6}, {6,7}, {7,8}, // Horizontales
        {0,2}, {0,3}, {1,3}, {1,4},               // Verticales
        {2,5}, {2,6}, {3,6}, {3,7}, {4,7}, {4,8}
    };

    public static boolean sonVecinas(int id1, int id2) {
        for (int[] par : VECINOS) {
            if ((par[0] == id1 && par[1] == id2) || (par[0] == id2 && par[1] == id1)) return true;
        }
        return false;
    }

   
    public static boolean hayContacto(Lado a, Lado b) {
        if (a.idCarta == b.idCarta) return true; 


        if (Math.abs(a.idCarta - b.idCarta) == 1 && mismaFila(a.idCarta, b.idCarta)) {
            return a.esArriba == b.esArriba;
        }

     
        if (sonVecinas(a.idCarta, b.idCarta) && !mismaFila(a.idCarta, b.idCarta)) {
            Lado superior = (a.altura > b.altura) ? a : b;
            Lado inferior = (a.altura > b.altura) ? b : a;
            return !superior.esArriba && inferior.esArriba;
        }
        return false;
    }

    private static boolean mismaFila(int id1, int id2) {
        if (id1 <= 1 && id2 <= 1) return true;
        if (id1 >= 2 && id1 <= 4 && id2 >= 2 && id2 <= 4) return true;
        return id1 >= 5 && id2 >= 5;
    }
}