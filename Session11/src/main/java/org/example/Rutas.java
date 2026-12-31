package org.example;

import java.io.IOException;
import java.nio.file.*;
import java.util.stream.Stream;

public class Rutas {

    static void main() throws IOException {
        FileSystem fs = FileSystems.getDefault();
        System.out.println("separador: " + fs.getSeparator());
        fs.getRootDirectories().forEach(p -> System.out.println("raíz: " + p));
        for (FileStore store : fs.getFileStores()) {
            System.out.println("almacén: " + store.type() + " " + store.name());
            break;
        }


        Path someFile = Path.of("/", "users", "joe", "docs", "some.txt");
        Path justSomeFile = someFile.getFileName();
        Path docsFolder = someFile.getParent();
        Path currentFolder = Path.of(".");
        Path acmeFile = docsFolder.resolve("../pics/acme.jpg");
        Path otherFile = someFile.resolveSibling("other.txt");
        Path normalizedAcmeFile = acmeFile.normalize();
        Path betweenSomeAndAcme = someFile.relativize(acmeFile);

        System.out.println(someFile);
        System.out.println(justSomeFile);
        System.out.println(docsFolder);
        System.out.println(currentFolder.toAbsolutePath().normalize());
        System.out.println(acmeFile);
        System.out.println(otherFile);
        System.out.println(normalizedAcmeFile);
        System.out.println(betweenSomeAndAcme);
        System.out.println("elementos: " + someFile.getNameCount() + " -> " + someFile.getName(1));




        // Java 22+: resolve con varios elementos en una sola llamada
        Path base = Path.of("/users/joe");
        System.out.println("Java 22 resolve: " + base.resolve("pics", "2026", "acme.jpg"));
        System.out.println("antes:           " + base.resolve("pics").resolve("2026").resolve("acme.jpg"));



        // toRealPath valida que exista
        try {
            someFile.toRealPath();
        } catch (IOException e) {
            System.out.println("toRealPath: " + e.getClass().getSimpleName() + " " + e.getMessage());
        }

        // Files.list devuelve un Stream que hay que cerrar
        try (Stream<Path> s = Files. list(Path.of("."))) {
            System.out.println("en la carpeta actual hay " + s.count() + " entradas");
        }


    }
}
