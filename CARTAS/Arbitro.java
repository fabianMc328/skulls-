import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Arbitro {
    private final List<Regla> reglamento = new ArrayList<>();

    public void agregarRegla(Regla r) {
        reglamento.add(r);
    }

    // Método principal: Ejecuta la fase de Asesinos y luego cuenta puntos
    public int pitar(List<Carta> mesa) {
        
        // --- FASE 1: ASESINATO DE REYES ---
        aplicarAsesinos(mesa);

        // --- FASE 2: PUNTUACIÓN ---
        int puntajeTotal = 0;
        System.out.println("\n--- RESULTADOS ---");
        for (Regla r : reglamento) {
            int pts = r.calcular(mesa);
            System.out.println(r.nombre() + ": " + pts + " pts");
            puntajeTotal += pts;
        }
        System.out.println("------------------");
        return puntajeTotal;
    }

    private void aplicarAsesinos(List<Carta> mesa) {
        // Usamos un Set para guardar los IDs de las cartas que van a morir
        // (Para no borrar una carta mientras todavía estamos revisando a sus vecinos)
        Set<Integer> cartasAFlip = new HashSet<>();

        // Lista auxiliar de todos los lados para buscar vecinos
        List<Lado> todos = mesa.stream()
            .flatMap(c -> Arrays.asList(c.arriba, c.abajo).stream())
            .collect(Collectors.toList());

        for (Lado posibleRey : todos) {
            if (posibleRey.figura == Figura.REY) {
                // Contar cuántos Truhanes (T) tiene pegados
                int criminalesCerca = 0;
                for (Lado vecino : todos) {
                    if (vecino.figura == Figura.TRUHAN) {
                        if (Mapa.hayContacto(posibleRey, vecino)) {
                            criminalesCerca++;
                        }
                    }
                }

                // Si hay 2 o más criminales, marcamos la carta para morir
                if (criminalesCerca >= 2) {
                    cartasAFlip.add(posibleRey.idCarta);
                    System.out.println("¡ASESINATO! El Rey en Carta " + posibleRey.idCarta + 
                                       " fue eliminado por " + criminalesCerca + " Truhanes.");
                }
            }
        }

        // Ejecutar las muertes (Voltear cartas a Vacio)
        for (Integer id : cartasAFlip) {
            mesa.set(id, new Carta(id, "VV"));
        }
    }
}