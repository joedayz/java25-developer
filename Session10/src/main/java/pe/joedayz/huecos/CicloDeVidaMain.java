package pe.joedayz.huecos;

import java.lang.ref.Cleaner;

/**
 * Creación, reasignación de referencias y elegibilidad para GC.
 * System.gc() es una sugerencia; Cleaner es la API moderna (finalize está deprecado).
 */
public class CicloDeVidaMain {

    private static final Cleaner CLEANER = Cleaner.create();

    static void main() {
        Producto a = new Producto("Te");
        Producto b = new Producto("Cafe");
        registrar(a);
        registrar(b);

        System.out.println("a y b apuntan a objetos distintos");
        a = b;
        System.out.println("a = b: Te quedó sin referencia → elegible para GC");

        b = null;
        a = null;
        System.out.println("a = null y b = null: Cafe también queda elegible");

        System.gc();
        esperarLimpieza();
        System.out.println("fin (el GC no está obligado a correr en este instante)");
    }

    private static void registrar(Producto producto) {
        String nombre = producto.nombre;
        CLEANER.register(producto, () -> System.out.println("  GC recogió " + nombre));
    }

    private static void esperarLimpieza() {
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    static final class Producto {
        final String nombre;

        Producto(String nombre) {
            this.nombre = nombre;
            System.out.println("new Producto(\"" + nombre + "\")");
        }
    }
}
