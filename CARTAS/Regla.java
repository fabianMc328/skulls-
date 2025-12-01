import java.util.List;

public interface Regla {
    int calcular(List<Carta> mesa);
    String nombre();
}