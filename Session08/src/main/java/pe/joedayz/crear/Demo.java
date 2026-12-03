package pe.joedayz.crear;

import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import java.util.List;

public class Demo {

    static void main() {

        IO.println(Stream.of("Café", "Té").toList());
        IO.println(Arrays.stream(new String[] {"Café", "Té"}).toList());
        IO.println(List.of("Café", "Té").stream().toList());

        IO.println(IntStream.range(1, 4).sum());
        IO.println(IntStream.iterate(1, n -> n < 4, n -> n + 1).sum());
        IO.println(IntStream.generate(() -> 2).limit(4).sum());


    }
}
