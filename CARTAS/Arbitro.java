import java.util.ArrayList;
import java.util.List;

public class Arbitro {
    private final List<Regla> reglamento = new ArrayList<>();

    public void agregarRegla(Regla r) {
        reglamento.add(r);
    }

    public int pitar(List<Carta> mesa) {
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
}