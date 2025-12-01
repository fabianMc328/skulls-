import java.util.Arrays;

public enum Figura {
    REY("R"), CABALLERO("C"), TRUHAN("T"), SACERDOTE("S"), ENAMORADO("E"), VACIO("V");

    public final String codigo;

    Figura(String codigo) {
        this.codigo = codigo;
    }

    public static Figura leer(String texto) {
        return Arrays.stream(values())
            .filter(f -> f.codigo.equalsIgnoreCase(texto))
            .findFirst().orElse(VACIO);
    }
}