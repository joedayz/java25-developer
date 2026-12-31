package org.example;

import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.stream.Stream;
import java.util.zip.*;

public class Zip {

    static void main() throws IOException, DataFormatException {

        Path work = Files.createTempDirectory("zipdemo");
        Path joe = work.resolve("joe");
        Files.createDirectories(joe.resolve("docs"));
        Files.createDirectories(joe.resolve("pics"));
        Files.writeString(joe.resolve("docs/some.txt"), "some ".repeat(200));
        Files.writeString(joe.resolve("docs/other.txt"), "other ".repeat(200));
        Files.write(joe.resolve("pics/acme.jpg"), new byte[2048]);


        // 1. ZipOutputStream: cada archivo es un ZipEntry
        Path zip = work.resolve("joe.zip");
        try (var out = new ZipOutputStream(Files.newOutputStream(zip));
             Stream<Path> files = Files.walk(joe)) {
            out.setLevel(Deflater.DEFAULT_COMPRESSION);
            for (Path source : files.filter(Files::isRegularFile).sorted().toList()) {
                out.putNextEntry(new ZipEntry(joe.relativize(source).toString()));
                out.write(Files.readAllBytes(source));
                out.closeEntry();
            }
        }
        System.out.println("joe.zip: " + Files.size(zip) + " bytes");

        // 2. ZipInputStream: leer las entradas
        try (var in = new ZipInputStream(Files.newInputStream(zip))) {
            ZipEntry e;
            while ((e = in.getNextEntry()) != null) {
                System.out.println("  " + e.getName() + " (" + in.readAllBytes().length + " bytes)");
            }
        }


        // 3. Zip como FileSystem: copiar con Files.copy dentro del zip
        Path zip2 = work.resolve("joe2.zip");
        try (FileSystem fs = FileSystems.newFileSystem(zip2, Map.of("create", "true"));
             Stream<Path> files = Files.walk(joe)) {
            for (Path source : files.sorted().toList()) {
                Path target = fs.getPath("/", joe.relativize(source).toString());
                if (Files.isDirectory(source)) {
                    Files.createDirectories(target);
                } else {
                    Files.copy(source, target);
                }
            }
        }


        try (FileSystem fs = FileSystems.newFileSystem(URI.create("jar:" + zip2.toUri()), Map.of());
             Stream<Path> s = Files.walk(fs.getPath("/"))) {
            s.filter(Files::isRegularFile).sorted().forEach(p -> System.out.println("  zipfs: " + p));
        }

        // 4. Java 25: Deflater e Inflater son AutoCloseable
        byte[] input = "Java 25 ".repeat(100).getBytes(StandardCharsets.UTF_8);
        byte[] buffer = new byte[1024];
        int compressed;
        try (Deflater deflater = new Deflater(Deflater.BEST_COMPRESSION)) {
            deflater.setInput(input);
            deflater.finish();
            compressed = deflater.deflate(buffer);
        }
        try (Inflater inflater = new Inflater()) {
            inflater.setInput(buffer, 0, compressed);
            byte[] result = new byte[input.length];
            int n = inflater.inflate(result);
            System.out.println("Deflater: " + input.length + " -> " + compressed + " bytes; Inflater: " + n + " bytes");
        }
    }
}
