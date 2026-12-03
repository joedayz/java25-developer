package pe.joedayz.lambdas;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class Demo {

    public static void main(String[] args) {
        var datos = List.of("Té", "Quitar", "Agua");

        var lambda = new ArrayList<>(datos);
        //lambda.removeIf(s -> s.startsWith("Q"));
        //lambda.removeIf(Filtro::quitar);  Method reference
        lambda.removeIf(s -> Filtro.quitar(s));
        IO.println(lambda);

        var a = new ArrayList<>(List.of("Té", "Café"));
        var b = new ArrayList<>(a);
        a.sort( (x, y) -> x.compareToIgnoreCase(y));
        b.sort(String::compareToIgnoreCase);
        IO.println(a.equals(b) + " " + a);


        var orden = new Orden("Café");
        Predicate<String> suelta = s -> orden.empieza(s);
        Predicate<String> atada = orden::empieza;
        IO.println(suelta.test("Café con leche") + " " + atada.test("Té"));


        Function<String, StringBuilder> crear = StringBuilder::new;
        IO.println(crear.apply("Café"));

        var menu = new ArrayList<>(List.of("Café", "Té", "Quitar"));
        menu.removeIf( (final var s) -> s.equals("Quitar"));
        menu.sort( (s1, s2) -> {
            return s1.compareTo(s2);
        });
        IO.println(menu);


        int extra = 1;
        IO.println(List.of("Café", "Té").stream().map(s -> s.length() + extra).toList());

        List.of("Café", "Té").forEach(_ -> { });
        try {
            Integer.parseInt("Café");
        } catch (NumberFormatException _) {
            IO.println("no es número");
        }
    }
}


class Filtro {
    static boolean quitar(String s) {
        return s.equals("Quitar");
    }
}

class Orden{
    private final String prefijo;

    Orden(String prefijo){
        this.prefijo = prefijo;
    }

    boolean empieza(String s){
        return s.startsWith(prefijo);
    }
}