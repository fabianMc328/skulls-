import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PuntosPareja implements Regla {
    private int maxParejas = 0;

    @Override
    public int calcular(List<Carta> mesa) {
        List<Lado> enamorados = mesa.stream()
            .flatMap(c -> Arrays.asList(c.arriba, c.abajo).stream())
            .filter(l -> l.figura == Figura.ENAMORADO)
            .collect(Collectors.toList());

        maxParejas = 0;
        buscar(enamorados, new boolean[enamorados.size()], 0, 0);
        return maxParejas * 6;
    }

    private void buscar(List<Lado> lista, boolean[] usados, int idx, int parejas) {
        if (idx >= lista.size()) {
            maxParejas = Math.max(maxParejas, parejas);
            return;
        }
        if (usados[idx]) {
            buscar(lista, usados, idx + 1, parejas);
            return;
        }

        for (int j = idx + 1; j < lista.size(); j++) {
            if (!usados[j] && Mapa.hayContacto(lista.get(idx), lista.get(j))) {
                usados[idx] = true; usados[j] = true;
                buscar(lista, usados, idx + 1, parejas + 1);
                usados[idx] = false; usados[j] = false;
            }
        }
        buscar(lista, usados, idx + 1, parejas);
    }

    @Override 
    public String nombre() { return "Enamorados"; }
}