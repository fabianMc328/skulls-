import java.util.ArrayList;
import java.util.List;

public class PruebasSkulls {

    public static void main(String[] args) {
        System.out.println("=== INICIANDO SUITE DE PRUEBAS ===");
        
        try {
            testAsesinatoDeRey();
            testRebelionMismoNivel(); // ¡Esta es la que te preocupaba!
            testRebelionExitosa();
            testAnarquia();
            testTruhanesMonogamos();
            testEnamoradosOptimos();
            
            System.out.println("\n✅ TODOS LOS TEST PASARON EXITOSAMENTE.");
        } catch (Exception e) {
            System.out.println("\n❌ ERROR CRÍTICO EN PRUEBAS:");
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }

    // --- HERRAMIENTAS DE PRUEBA ---
    
    // Método para crear una mesa vacía rápidamente
    private static List<Carta> prepararMesa() {
        List<Carta> mesa = new ArrayList<>();
        for (int i = 0; i < 9; i++) mesa.add(new Carta(i, "VV"));
        return mesa;
    }

    // Método "Assert": Si la condición es falsa, detiene el programa y grita error
    private static void afirmar(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new RuntimeException("FALLO TEST: " + mensaje);
        } else {
            System.out.println("   [OK] " + mensaje);
        }
    }

    // --- CASOS DE PRUEBA ---

    /**
     * PRUEBA 1: El Asesino
     * Objetivo: Verificar que un Rey rodeado de 2 Truhanes muere (se vuelve VV).
     */
    private static void testAsesinatoDeRey() {
        System.out.println("\nEjecutando: testAsesinatoDeRey...");
        List<Carta> mesa = prepararMesa();
        Arbitro arbitro = configurarArbitro();

        // Escenario: Rey en 4, Truhanes en 3 y 5 (Vecinos)
        mesa.set(3, new Carta(3, "TV"));
        mesa.set(4, new Carta(4, "RV")); 
        mesa.set(5, new Carta(5, "TV"));

        // Ejecutar
        arbitro.pitar(mesa);

        // Validar: La carta 4 debe ser ahora VV (Figura VACIO)
        boolean reyMurio = mesa.get(4).tiene(Figura.VACIO) && !mesa.get(4).tiene(Figura.REY);
        
        afirmar(reyMurio, "El Rey debe haber sido eliminado y la carta debe ser VV.");
    }

    /**
     * PRUEBA 2: Rebelión Fallida (Tu duda principal)
     * Objetivo: Campesino al MISMO NIVEL que el Rey NO suma puntos.
     */
    private static void testRebelionMismoNivel() {
        System.out.println("\nEjecutando: testRebelionMismoNivel...");
        List<Carta> mesa = prepararMesa();
        Regla reglaRebelion = new PuntosRebelion(); // Probamos la regla aislada

        // Escenario: Rey Arriba (1) y Campesino Arriba (0). Mismo nivel (6).
        mesa.set(0, new Carta(0, "CV"));
        mesa.set(1, new Carta(1, "RV"));

        int puntos = reglaRebelion.calcular(mesa);

        // Validar: Debe ser 0 porque 6 no es mayor que 6.
        afirmar(puntos == 0, "Campesino a misma altura que Rey suma 0 puntos. (Obtenido: " + puntos + ")");
    }

    /**
     * PRUEBA 3: Rebelión Exitosa
     * Objetivo: Campesino ARRIBA y Rey ABAJO suma 2 puntos.
     */
    private static void testRebelionExitosa() {
        System.out.println("\nEjecutando: testRebelionExitosa...");
        List<Carta> mesa = prepararMesa();
        Regla reglaRebelion = new PuntosRebelion();

        // Escenario: Campesino en la cima (0), Rey en el suelo (8)
        mesa.set(0, new Carta(0, "CV")); // Altura 6
        mesa.set(8, new Carta(8, "RV")); // Altura 2

        int puntos = reglaRebelion.calcular(mesa);

        afirmar(puntos == 2, "Campesino más alto que Rey debe sumar 2 puntos.");
    }

    /**
     * PRUEBA 4: Anarquía
     * Objetivo: Si no hay reyes, cada campesino vale 1 punto.
     */
    private static void testAnarquia() {
        System.out.println("\nEjecutando: testAnarquia...");
        List<Carta> mesa = prepararMesa();
        Regla reglaRebelion = new PuntosRebelion();

        // Escenario: 3 Campesinos, 0 Reyes.
        mesa.set(0, new Carta(0, "CV"));
        mesa.set(1, new Carta(1, "CV"));
        mesa.set(2, new Carta(2, "CV"));

        int puntos = reglaRebelion.calcular(mesa);

        afirmar(puntos == 3, "Sin reyes, 3 campesinos deben sumar 3 puntos.");
    }

    /**
     * PRUEBA 5: Truhanes Monógamos
     * Objetivo: Un Truhan rodeado de 3 curas solo suma 2 puntos (no 6).
     */
    private static void testTruhanesMonogamos() {
        System.out.println("\nEjecutando: testTruhanesMonogamos...");
        List<Carta> mesa = prepararMesa();
        Regla reglaVecinos = new PuntosVecinos();

        // Escenario: Truhan en 4. Sacerdotes en 3, 5 y 1 (Arriba).
        // El Truhan toca a 3 sacerdotes distintos.
        mesa.set(4, new Carta(4, "TV")); 
        mesa.set(3, new Carta(3, "SV"));
        mesa.set(5, new Carta(5, "SV"));
        mesa.set(1, new Carta(1, "VS")); // Sacerdote abajo en la carta 1 toca al Truhan

        int puntos = reglaVecinos.calcular(mesa);

        afirmar(puntos == 2, "Un Truhan solo debe sumar una vez, aunque tenga muchos curas.");
    }

    /**
     * PRUEBA 6: Enamorados
     * Objetivo: Verificar que 2 'E' se conectan.
     */
    private static void testEnamoradosOptimos() {
        System.out.println("\nEjecutando: testEnamoradosOptimos...");
        List<Carta> mesa = prepararMesa();
        Regla reglaParejas = new PuntosPareja();

        // Escenario: Carta 2 y 3 (vecinas) tienen E arriba.
        mesa.set(2, new Carta(2, "EV"));
        mesa.set(3, new Carta(3, "EV"));

        int puntos = reglaParejas.calcular(mesa);

        afirmar(puntos == 6, "Una pareja de Enamorados debe sumar 6 puntos.");
    }

    // Helper para armar el árbitro completo
    private static Arbitro configurarArbitro() {
        Arbitro a = new Arbitro();
        a.agregarRegla(new PuntosRealeza());
        a.agregarRegla(new PuntosVecinos());
        a.agregarRegla(new PuntosPareja());
        a.agregarRegla(new PuntosRebelion());
        return a;
    }
}