import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PuntosRebelion implements Regla {
    @Override
    public int calcular(List<Carta> mesa) {
        int puntos = 0;
        
        // 1. Obtener todos los lados (mitades de cartas)
        List<Lado> todos = mesa.stream()
            .flatMap(c -> Arrays.asList(c.arriba, c.abajo).stream())
            .collect(Collectors.toList());

        // 2. Separar Campesinos (Caballeros) y Reyes
        List<Lado> campesinos = todos.stream()
            .filter(l -> l.figura == Figura.CABALLERO)
            .collect(Collectors.toList());
            
        List<Lado> reyes = todos.stream()
            .filter(l -> l.figura == Figura.REY)
            .collect(Collectors.toList());

        // --- LÓGICA ACTUALIZADA ---
        
        // CASO A: NO HAY REYES (Anarquía / República)
        // Si no hay reyes vivos, cada campesino suma 1 punto automáticamente.
        if (reyes.isEmpty()) {
            return campesinos.size() * 1; 
        }

        // CASO B: HAY REYES (Rebelión)
        // Si hay reyes, solo puntúan los campesinos que estén "por encima" de algún rey.
        for (Lado campesino : campesinos) {
            boolean esRebelde = reyes.stream()
                .anyMatch(rey -> rey.altura < campesino.altura);

            if (esRebelde) {
                puntos += 2;
            }
        }

        return puntos;
    }

    @Override
    public String nombre() { return "Campesinos"; }
}