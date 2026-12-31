package pe.joedayz.huecos;

/**
 * Pattern matching para switch (JEP 441, estable desde 21; el examen Java 25 lo exige).
 * Primitivos en patrones (JEP 507) siguen en preview: no van al examen.
 */
public class SwitchPatronesMain {

    static void main() {
        System.out.println(formatear(42));
        System.out.println(formatear(3.14));
        System.out.println(formatear("java"));
        System.out.println(formatear(new Punto(3, 4)));
        System.out.println(formatear(null));
    }

    static String formatear(Object valor) {
        return switch (valor) {
            case null -> "nulo";
            case Integer i -> "entero: " + i;
            case Double d -> "decimal: " + d;
            case String s when s.isBlank() -> "texto vacío";
            case String s -> "texto: " + s;
            case Punto(int x, int y) -> "punto (%d, %d)".formatted(x, y);
            default -> "tipo desconocido";
        };
    }

    record Punto(int x, int y) {}
}
