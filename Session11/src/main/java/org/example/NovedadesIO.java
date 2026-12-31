package org.example;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class NovedadesIO {

    public static void main(String[] args) throws IOException {


        // Java 24: Reader.of crea un Reader a partir de cualquier CharSequence
        Reader reader = Reader.of("uno\ndos\ntres");



        // Java 25: leer todo el contenido de un Reader
        List<String> lines = reader.readAllLines();
        IO.println("readAllLines: " + lines);

        try (Reader in = new StringReader("Hola\nJava 25")) {
            IO.println("readAllAsString: " + in.readAllAsString().replace("\n", " | "));
        }


        // Java 22: Path.resolve con varios elementos
        Path dir = Files.createTempDirectory("java25");
        Path file = dir.resolve("docs", "2026", "notas.txt");
        Files.createDirectories(file.getParent());
        Files.writeString(file, "línea 1\nlínea 2\n");
        IO.println("resolve: " + dir.relativize(file));

        // Reader de archivo + readAllLines (Java 25) dentro de try-with-resources
        try (Reader in = Files.newBufferedReader(file)) {
            IO.println("archivo: " + in.readAllLines());
        }

        // Java 25: IO.readln lee de System.in (UTF-8 por defecto)
        String respuesta = IO.readln("¿Te gusta Java 25? ");
        IO.println("Respuesta: " + respuesta);

    }
}
