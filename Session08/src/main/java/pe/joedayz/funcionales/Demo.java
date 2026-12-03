package pe.joedayz.funcionales;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

public class Demo {

    static void main() {
        var menu = new ArrayList<Plato>();
        menu.add(new Plato("Té", 2));
        menu.add(new Plato("Café", 3));
        menu.add(new Plato("Café", 1));


        menu.sort(Comparator.comparing(Plato::nombre).thenComparingInt(Plato::precio));
        IO.println(menu);
        menu.sort(Comparator.comparing(Plato::nombre).thenComparingInt(Plato::precio).reversed());
        IO.println(menu);

        var conNulo = new ArrayList<Plato>();
        conNulo.add(new Plato("Té", 2));
        conNulo.add(null);
        conNulo.add(new Plato("Café", 1));
        try {
            conNulo.sort(Comparator.comparing(Plato::nombre));
        } catch (NullPointerException e) {
            IO.println(e.getClass().getSimpleName());
        }
        conNulo.sort(Comparator.nullsFirst(Comparator.comparing(Plato::nombre)));
        IO.println(conNulo);


        var carta = new ArrayList<>(List.of(
                new Comida("Torta", 3),
                new Comida("Galleta", 2),
                new Bebida("Té", 2),
                new Bebida("Café", 1)));

        Predicate<Producto> esComida = p -> p instanceof Comida;
        Predicate<Producto> barato = p -> p.precio() < 2;

        carta.removeIf(esComida.negate().or(barato));
        IO.println(carta);

        carta.removeIf(Predicate.isEqual(new Comida("Torta", 3)));
        IO.println(carta);

        IO.println(Predicate.not(String::isBlank).test("Café"));


        //List.of("Cafe").forEach(_ -> IO.println(_));
    }
}


interface Producto {
    String nombre();
    int precio();
}


record Comida(String nombre, int precio) implements Producto { }

record Bebida(String nombre, int precio) implements Producto { }

record Plato(String nombre, int precio) { }
