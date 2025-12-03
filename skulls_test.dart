import 'package:test/test.dart';

class Carta {
  final int id;
  String arriba;
  String abajo;

  Carta(this.id, this.arriba, this.abajo);
}


// Representa quién toca a quién en la pirámide de tu dibujo
// ESTE MAPA CONECTA TODO: LADOS, ARRIBA Y ABAJO
List<int> obtenerVecinos(int id) {
  const mapa = {
    // FILA 1 (Arriba)
    // El 0 toca a su vecino derecho (1) y a los de abajo (2, 3)
    0: [1, 2, 3],       
    // El 1 toca a su vecino izquierdo (0) y a los de abajo (3, 4)
    1: [0, 3, 4],
    
    // FILA 2 (Medio)
    // El 2 toca a los de arriba (0), vecino der (3) y abajo (5, 6)
    2: [0, 3, 5, 6],    
    // El 3 es el centro: toca a TODOS sus rodeantes
    3: [0, 1, 2, 4, 6, 7], 
    // El 4 toca arriba (1), vecino izq (3) y abajo (7, 8)
    4: [1, 3, 7, 8],

    // FILA 3 (Abajo)
    // Solo tocan a los de arriba y a sus lados
    5: [2, 6],       // Toca al 6 (der)
    6: [2, 3, 5, 7], // Toca al 5 (izq) y 7 (der)
    7: [3, 4, 6, 8], // Toca al 6 (izq) y 8 (der)
    8: [4, 7]        // Toca al 7 (izq)
  };
  return mapa[id] ?? [];
}


void imprimirPiramide(List<Carta> mesa) {
  void dibujarFila(List<int> ids, String padding) {
    String lineaTecho = padding;
    String lineaArriba = padding;
    String lineaMedio = padding;
    String lineaAbajo = padding;
    String lineaSuelo = padding;

    for (int id in ids) {
      var c = mesa[id];
      lineaTecho += " ┌───┐ ";
      lineaArriba += " | ${c.arriba} | ";
      lineaMedio  += " |---| ";
      lineaAbajo  += " | ${c.abajo} | "; 
      lineaSuelo  += " └───┘ ";
    }
    print(lineaTecho);
    print(lineaArriba);
    print(lineaMedio);
    print(lineaAbajo);
    print(lineaSuelo);
  }

  print("\n--- ESTADO DE LA MESA ---");

  dibujarFila([0, 1], "      "); 

  dibujarFila([2, 3, 4], "   ");

  dibujarFila([5, 6, 7, 8], "");
  print("-------------------------\n");
}


int calcularPuntosVerdugo(List<Carta> mesa, int idVerdugo) {
  Set<int> visitados = {};
  List<int> cola = [idVerdugo];
  int puntos = 0;

  while (cola.isNotEmpty) {
    int actual = cola.removeAt(0);
    
    for (int vecinoId in obtenerVecinos(actual)) {
      if (vecinoId >= mesa.length) continue;
      if (visitados.contains(vecinoId)) continue; 

      Carta c = mesa[vecinoId];
      

      bool esTruhan = (c.arriba == "T" || c.abajo == "T");

      if (esTruhan) {
        visitados.add(vecinoId); 
        cola.add(vecinoId);      
      
        if (c.arriba == "T") puntos++;
        if (c.abajo == "T") puntos++;
      }
    }
  }
  return puntos;
}


void main() {
  test('Caso de la Foto: V=3', () {
    // 1. Crear mesa vacía de 9 cartas
    List<Carta> mesa = List.generate(9, (i) => Carta(i, " ", " "));

    // 2. CONFIGURAR SEGÚN TU DIBUJO
    
    // Carta 0 (Arriba Izq): Tiene el Verdugo abajo
    mesa[0].abajo = "V"; 

    // Carta 2 (Abajo del Verdugo): Tiene Truhan Arriba y Truhan Abajo
    mesa[2].arriba = "T";
    mesa[2].abajo  = "T";

    // Carta 6 (Abajo de la carta 2): Tiene Truhan Arriba
    mesa[6].arriba = "T";
    
    // --- AQUÍ OCURRE LA MAGIA VISUAL ---
    imprimirPiramide(mesa); 

    // 3. Ejecutar lógica
    int resultado = calcularPuntosVerdugo(mesa, 0);
    print("PUNTOS OBTENIDOS: $resultado");

    // 4. Validar que de 3 (Como en tu dibujo)
    expect(resultado, equals(3));
  });


test('Caso de la Foto: V=10', () {
    // 1. Crear mesa vacía de 9 cartas
    List<Carta> mesa = List.generate(9, (i) => Carta(i, " ", " "));

    // 2. CONFIGURAR SEGÚN TU DIBUJO
    
    // Carta 0 (Arriba Izq): Tiene el Verdugo abajo
    mesa[0].abajo = "V"; 
    mesa[1].abajo = "T";

    // Carta 2 (Abajo del Verdugo): Tiene Truhan Arriba y Truhan Abajo
    mesa[2].arriba = "T";
    mesa[2].abajo  = "T";
mesa[4].arriba = "T";
    // Carta 6 (Abajo de la carta 2): Tiene Truhan Arriba
    mesa[6].arriba = "T";
    
    imprimirPiramide(mesa); 

    // 3. Ejecutar lógica
    int resultado = calcularPuntosVerdugo(mesa, 0);
    print("PUNTOS OBTENIDOS: $resultado");

    // 4. Validar que de 3 (Como en tu dibujo)
    expect(resultado, equals(5));
  });

test('Caso de la Foto: V=10', () {
    // 1. Crear mesa vacía de 9 cartas
    List<Carta> mesa = List.generate(9, (i) => Carta(i, " ", " "));


    
    // Carta 0 (Arriba Izq): Tiene el Verdugo abajo
    mesa[0].abajo = "V"; 
    mesa[1].abajo = "T";

    // Carta 2 (Abajo del Verdugo): Tiene Truhan Arriba y Truhan Abajo
    mesa[2].arriba = "T";
    mesa[2].abajo  = "T";
    mesa[3].arriba = "V";
mesa[4].arriba = "T";
    // Carta 6 (Abajo de la carta 2): Tiene Truhan Arriba
    mesa[6].arriba = "T";
    
    imprimirPiramide(mesa); 

    // 3. Ejecutar lógica
    int resultado = calcularPuntosVerdugo(mesa, 0);
    print("PUNTOS OBTENIDOS: $resultado");

    // 4. Validar que de 3 (Como en tu dibujo)
    expect(resultado, equals(10));
  });

}