import 'package:test/test.dart';

class Carta {
  final int id;
  String arriba;
  String abajo;

  Carta(this.id, this.arriba, this.abajo);
}


// Representa quién toca a quién en la pirámide de tu dibujo
List<int> obtenerVecinos(int id) {
  const mapa = {

    0: [2, 3],       
    1: [3, 4],
    
    
    2: [0, 5, 6],    
    3: [0, 1, 6, 7], 
    4: [1, 7, 8],


    5: [2],
    6: [2, 3],
    7: [3, 4],
    8: [4]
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
mesa[3].arriba = "v";
    // Carta 2 (Abajo del Verdugo): Tiene Truhan Arriba y Truhan Abajo
    mesa[2].arriba = "T";
    mesa[2].abajo  = "T";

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