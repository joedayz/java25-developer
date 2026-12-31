package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.PosixFileAttributes;
import java.nio.file.attribute.PosixFilePermissions;
import java.time.Instant;
import java.util.Comparator;
import java.util.stream.Stream;

public class Archivos {

    static void main() throws IOException {
        Path root = Files.createTempDirectory("users");
        Path joe = root.resolve("joe");
        Path docs = Files.createDirectories(joe.resolve("docs"));
        Path pics = Files.createDirectories(joe.resolve("pics"));
        Files.writeString(docs.resolve("some.txt"), "some\n");
        Files.writeString(docs.resolve("other.txt"), "other\n");
        Files.write(pics.resolve("acme.jpg"), new byte[640]);
        Path link = Files.createSymbolicLink(pics.resolve("s.txt"), docs.resolve("some.txt"));

        /**
         * Directorio temporal
         * └── users123456789/          ← root (el sufijo es generado)
         *     └── joe/
         *         ├── docs/
         *         │   ├── some.txt     → contiene "some\n"
         *         │   └── other.txt    → contiene "other\n"
         *         └── pics/
         *             ├── acme.jpg     → 640 bytes
         *             └── s.txt ───────── enlace simbólico a docs/some.txt
         */

        // Navegar
        System.out.println("-- list");
        try (Stream<Path> s = Files.list(joe)) {
            s.sorted().forEach(p -> System.out.println(joe.relativize(p)));
        }

        System.out.println("-- walk *.txt");
        try (Stream<Path> s = Files.walk(joe)) {
            s.map(Path::toString).filter(p -> p.endsWith("txt")).sorted()
                    .forEach(p -> System.out.println(joe.relativize(Path.of(p))));
        }
        System.out.println("enlace -> " + joe.relativize(Files.readSymbolicLink(link)));


        //propiedades
        Path acme = pics.resolve("acme.jpg");
        System.out.println("-- propiedades");
        System.out.println("isDirectory: " + Files.isDirectory(acme));
        System.out.println("isRegularFile: " + Files.isRegularFile(acme));
        System.out.println("isSymbolicLink: " + Files.isSymbolicLink(link));
        System.out.println("isSameFile: " + Files.isSameFile(link, docs.resolve("some.txt")));
        System.out.println("probeContentType: " + Files.probeContentType(docs.resolve("some.txt")));
        PosixFileAttributes fa = Files.readAttributes(acme, PosixFileAttributes.class);
        System.out.println("size: " + fa.size());
        System.out.println("permisos: " + PosixFilePermissions.toString(fa.permissions()));

        // Crear
        System.out.println("-- crear");
        Path backup = joe.resolve("backup/docs");
        try {
            Files.createDirectory(backup);
        } catch (NoSuchFileException e) {
            System.out.println("createDirectory sin carpeta padre: NoSuchFileException");
        }
        if (Files.notExists(backup)) {
            Files.createDirectories(backup);
        }
        Path readme = backup.resolve("../readme.txt").normalize();
        Files.writeString(readme, "Backup time: " + Instant.parse("2026-10-14T20:00:00Z"));
        try (Stream<String> lines = Files.lines(readme)) {
            lines.forEach(System.out::println);
        }


        // Temporales
        Path tempDir = Files.createTempDirectory("TEMP");
        Path tempFile = Files.createTempFile(tempDir, "TEMP", ".tmp");
        System.out.println("temporal: " + tempFile.getFileName().toString().startsWith("TEMP"));
        Files.deleteIfExists(tempFile);
        Files.deleteIfExists(tempDir);


        // Copiar: copy no copia el contenido de las carpetas
        System.out.println("-- copiar y mover");
        try (Stream<Path> s = Files.list(docs)) {
            for (Path file : s.toList()) {
                Files.copy(file, backup.resolve(file.getFileName()),
                        StandardCopyOption.COPY_ATTRIBUTES, StandardCopyOption.REPLACE_EXISTING);
            }
        }


        // Mover: una carpeta se mueve con todo su contenido (mismo almacenamiento)
        Path archive = joe.resolve("archive");
        Files.move(joe.resolve("backup"), archive, StandardCopyOption.ATOMIC_MOVE);
        try (Stream<Path> s = Files.walk(archive)) {
            s.sorted().forEach(p -> System.out.println(joe.relativize(p)));
        }



        // Borrar: primero el contenido, después las carpetas
        try {
            Files.delete(archive);
        } catch (IOException e) {
            System.out.println("delete de carpeta no vacía: " + e.getClass().getSimpleName());
        }
        try (Stream<Path> s = Files.walk(root)) {
            s.sorted(Comparator.reverseOrder()).forEach(p -> {
                try {
                    Files.delete(p);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        System.out.println("borrado: " + Files.notExists(root));




    }
}
