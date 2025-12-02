import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PuntosVecinos implements Regla {
    @Override
    public int calcular(List<Carta> mesa) {
        int puntos = 0;

   
        List<Lado> todosLosLados = mesa.stream()
            .flatMap(c -> Arrays.asList(c.arriba, c.abajo).stream())
            .collect(Collectors.toList());

      
        List<Lado> truhanes = todosLosLados.stream()
            .filter(l -> l.figura == Figura.TRUHAN)
            .collect(Collectors.toList());

      
        for (Lado truhan : truhanes) {
            boolean perdonado = false;

          
            for (Lado posibleSacerdote : todosLosLados) {
                if (posibleSacerdote.figura == Figura.SACERDOTE) {
                    if (Mapa.hayContacto(truhan, posibleSacerdote)) {
                        perdonado = true;
                        break; 
                    }
                }
            }

            if (perdonado) {
                puntos += 2;
            }
        }

        return puntos;
    }

    @Override 
    public String nombre() { return "Truhanes"; }
}