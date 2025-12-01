import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// --- MODELO DE DATOS ---

class Seccion {
    public String tipo; // "R", "C", "T", "S" o "V"
    public int altura; 

    public Seccion(String tipo, int altura) {
        this.tipo = tipo;
        this.altura = altura;
    }
}

class CartaDeJuego {
    public int indice;
    public Seccion parteSuperior;
    public Seccion parteInferior;
    public String textoVisible; 

    public CartaDeJuego(int indice, String entradaUsuario) {
        this.indice = indice;
        
        // Limpieza y validación
        entradaUsuario = entradaUsuario.toUpperCase().trim();
        if (entradaUsuario.length() < 2) entradaUsuario = "VV"; 
        this.textoVisible = entradaUsuario;

        // LÓGICA DE ALTURAS
        int altSup = 0;
        int altInf = 0;

        if (indice <= 1) { 
            altSup = 6; altInf = 5;
        } else if (indice <= 4) { 
            altSup = 4; altInf = 3;
        } else { 
            altSup = 2; altInf = 1;
        }

        this.parteSuperior = new Seccion(String.valueOf(entradaUsuario.charAt(0)), altSup);
        this.parteInferior = new Seccion(String.valueOf(entradaUsuario.charAt(1)), altInf);
    }

    // Ayuda para saber si la carta contiene cierto tipo (Arriba o Abajo)
    public boolean contiene(String tipoBuscado) {
        return parteSuperior.tipo.equals(tipoBuscado) || parteInferior.tipo.equals(tipoBuscado);
    }
}

// --- MOTOR LÓGICO ---

class Arbitro {
    
    public void procesarPuntuacion(List<CartaDeJuego> tablero) {
        int puntosReyes = 0;
        int puntosTruhanes = 0;
        
        // --- 1. LÓGICA DE REYES (Intacta) ---
        List<Seccion> poblacionReyes = new ArrayList<>();
        for (CartaDeJuego c : tablero) {
            if (esSubditoValido(c.parteSuperior.tipo)) poblacionReyes.add(c.parteSuperior);
            if (esSubditoValido(c.parteInferior.tipo)) poblacionReyes.add(c.parteInferior);
        }

        System.out.println("\n--- DETALLE REYES ---");
        for (CartaDeJuego c : tablero) {
            if (c.parteSuperior.tipo.equals("R")) {
                int pts = contarInferiores(c.parteSuperior.altura, poblacionReyes);
                if (pts > 0) {
                    System.out.printf("Rey en Carta %d (SUP) -> +%d pts\n", c.indice, pts);
                    puntosReyes += pts;
                }
            }
            if (c.parteInferior.tipo.equals("R")) {
                int pts = contarInferiores(c.parteInferior.altura, poblacionReyes);
                if (pts > 0) {
                    System.out.printf("Rey en Carta %d (INF) -> +%d pts\n", c.indice, pts);
                    puntosReyes += pts;
                }
            }
        }

        // --- 2. LÓGICA TRUHANES Y SACERDOTES (Actualizada) ---
        // Regla: Si son vecinos (se tocan de cualquier forma), suman 2 puntos.
        
        System.out.println("\n--- DETALLE TRUHANES/SACERDOTES ---");
        
        // LISTA COMPLETA DE VECINOS (Todos los contactos posibles en la pirámide)
        int[][] todosLosVecinos = {
            // Vecinos Horizontales (Lado a lado)
            {0,1}, {2,3}, {3,4}, {5,6}, {6,7}, {7,8},
            
            // Vecinos Verticales/Diagonales (Soportes directos)
            // Una carta es vecina de las dos sobre las que se apoya
            {0,2}, {0,3}, // 0 toca a 2 y 3
            {1,3}, {1,4}, // 1 toca a 3 y 4
            {2,5}, {2,6}, // 2 toca a 5 y 6
            {3,6}, {3,7}, // 3 toca a 6 y 7
            {4,7}, {4,8}  // 4 toca a 7 y 8
        };

        for (int[] par : todosLosVecinos) {
            CartaDeJuego c1 = tablero.get(par[0]);
            CartaDeJuego c2 = tablero.get(par[1]);

            boolean conexionValida = false;

            // Buscamos la pareja Truhan (T) <-> Sacerdote (S) en cualquier orden
            if (c1.contiene("T") && c2.contiene("S")) conexionValida = true;
            else if (c1.contiene("S") && c2.contiene("T")) conexionValida = true;

            if (conexionValida) {
                System.out.printf("Vecinos T-S (Cartas %d y %d) -> +2 pts\n", c1.indice, c2.indice);
                puntosTruhanes += 2;
            }
        }

        // --- RESUMEN FINAL ---
        int total = puntosReyes + puntosTruhanes;
        System.out.println("-------------------------");
        System.out.println("PUNTOS REYES/CAMPESINOS: " + puntosReyes);
        System.out.println("PUNTOS TRUHANES (T-S):   " + puntosTruhanes);
        System.out.println("TOTAL FINAL:             " + total);
    }

    private int contarInferiores(int alturaRey, List<Seccion> poblacion) {
        int contador = 0;
        for (Seccion s : poblacion) {
            if (s.altura < alturaRey) contador++;
        }
        return contador;
    }

    private boolean esSubditoValido(String tipo) {
        return tipo.equals("R") || tipo.equals("C");
    }
}

// --- INTERFAZ Y CONTROL ---

public class Skulls { 

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Arbitro juez = new Arbitro();
        
        List<CartaDeJuego> mesa = new ArrayList<>();
        for(int i = 0; i < 9; i++) {
            mesa.add(new CartaDeJuego(i, "VV"));
        }

        boolean enEdicion = true;

        System.out.println("=== SKULLS: CONFIGURADOR ===");

        while (enEdicion) {
            graficarTablero(mesa);
            mostrarLeyenda(); 

            System.out.print("\n>>> Selecciona CARTA a editar (0-8): ");
            int idx = -1;
            try {
                idx = entrada.nextInt();
            } catch (Exception e) {
                entrada.next(); 
            }

            if (idx >= 0 && idx <= 8) {
                System.out.print(">>> Ingresa VALOR (ej. RC, TS, VV): ");
                String val = entrada.next();
                
                mesa.set(idx, new CartaDeJuego(idx, val));
                System.out.println("-> OK");
            } else {
                System.out.println("-> ERROR");
            }

            System.out.print("\n¿Continuar editando? (S/N): ");
            String confirmacion = entrada.next();

            if (confirmacion.equalsIgnoreCase("N")) {
                enEdicion = false; 
            }
        }

        juez.procesarPuntuacion(mesa);
        entrada.close();
    }

    public static void mostrarLeyenda() {
        System.out.println("\n  [ R=Rey, C=Caballero, T=Truhan, S=Sacerdote, V=Vacío ]");
    }

    public static void graficarTablero(List<CartaDeJuego> m) {
        System.out.println("\n      --- MESA ---");
        System.out.printf("          [%s]₀   [%s]₁\n", m.get(0).textoVisible, m.get(1).textoVisible);
        System.out.printf("      [%s]₂   [%s]₃   [%s]₄\n", m.get(2).textoVisible, m.get(3).textoVisible, m.get(4).textoVisible);
        System.out.printf("  [%s]₅   [%s]₆   [%s]₇   [%s]₈\n", m.get(5).textoVisible, m.get(6).textoVisible, m.get(7).textoVisible, m.get(8).textoVisible);
    }
}