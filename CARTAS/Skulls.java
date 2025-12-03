import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Skulls {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        Arbitro arbitro = new Arbitro();
        arbitro.agregarRegla(new PuntosRealeza());
        arbitro.agregarRegla(new PuntosVecinos()); // Truhanes (Lógica corregida)
        arbitro.agregarRegla(new PuntosPareja()); // Enamorados
        arbitro.agregarRegla(new PuntosRebelion()); // <-- ¡NUEVA REGLA!

        List<Carta> mesa = new ArrayList<>();
        for (int i = 0; i < 9; i++) mesa.add(new Carta(i, "VV"));

        boolean jugando = true;
        System.out.println("=== SKULLS: EDICION REBELION ===");

        while (jugando) {
            verMesa(mesa);
            
            // IMPORTANTE: Como el Asesino modifica la mesa PERMANENTEMENTE,
            // para mostrar el "Total Actual" sin destruir tu edición mientras juegas,
            // le pasamos al árbitro una COPIA de la mesa.
            List<Carta> copiaMesa = copiarMesa(mesa);
            int total = arbitro.pitar(copiaMesa);
            
            System.out.println(">> TOTAL (PREDICCIÓN): " + total);

            System.out.print("\nEditar Carta (0-8) o -1 para salir: ");
            try {
                int id = Integer.parseInt(scanner.next());
                if (id == -1) jugando = false;
                else if (id >= 0 && id <= 8) {
                    System.out.print("Valor (ej. RE, TS, VV): ");
                    String val = scanner.next();
                    mesa.set(id, new Carta(id, val));
                }
            } catch (Exception e) {
                scanner.next();
            }
        }
        scanner.close();
    }

    // Helper para no destruir la mesa real mientras calculamos predicciones
    static List<Carta> copiarMesa(List<Carta> original) {
        List<Carta> copia = new ArrayList<>();
        for(Carta c : original) {
            String codigo = c.arriba.figura.codigo + c.abajo.figura.codigo;
            copia.add(new Carta(c.id, codigo));
        }
        return copia;
    }

    static void verMesa(List<Carta> m) {
        System.out.println("\n      [ MESA ]");
        System.out.printf("          [%s]₀   [%s]₁\n", txt(m,0), txt(m,1));
        System.out.printf("      [%s]₂   [%s]₃   [%s]₄\n", txt(m,2), txt(m,3), txt(m,4));
        System.out.printf("  [%s]₅   [%s]₆   [%s]₇   [%s]₈\n", txt(m,5), txt(m,6), txt(m,7), txt(m,8));
    }

    static String txt(List<Carta> m, int i) {
        return m.get(i).arriba.figura.codigo + m.get(i).abajo.figura.codigo;
    }
}