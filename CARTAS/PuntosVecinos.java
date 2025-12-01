import java.util.List;

public class PuntosVecinos implements Regla {
    @Override
    public int calcular(List<Carta> mesa) {
        int total = 0;
        for (int i = 0; i < mesa.size(); i++) {
            for (int j = i + 1; j < mesa.size(); j++) {
                Carta c1 = mesa.get(i);
                Carta c2 = mesa.get(j);
                
                if (Mapa.sonVecinas(c1.id, c2.id)) {
                    boolean hayT = c1.tiene(Figura.TRUHAN) || c2.tiene(Figura.TRUHAN);
                    boolean hayS = c1.tiene(Figura.SACERDOTE) || c2.tiene(Figura.SACERDOTE);
                    
                    if (hayT && hayS) total += 2;
                }
            }
        }
        return total;
    }

    @Override 
    public String nombre() { return "Truhanes"; }
}