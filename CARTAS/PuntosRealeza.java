import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PuntosRealeza implements Regla {
    @Override
    public int calcular(List<Carta> mesa) {
        int total = 0;
        List<Lado> todos = mesa.stream()
            .flatMap(c -> Arrays.asList(c.arriba, c.abajo).stream())
            .collect(Collectors.toList());

        for (Lado actual : todos) {
            if (actual.figura == Figura.REY) {
                long subditos = todos.stream()
                    .filter(l -> l.figura == Figura.REY || l.figura == Figura.CABALLERO)
                    .filter(l -> l.altura < actual.altura)
                    .count();
                total += subditos;
            }
        }
        return total;
    }
    
    @Override 
    public String nombre() { return "Reyes"; }
}