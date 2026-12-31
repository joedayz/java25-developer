package pe.joedayz.huecos;

/**
 * JEP 513 (Java 25): código antes de this(...) / super(...).
 * Sigue prohibido usar this (el objeto) antes de que el constructor de la superclase termine.
 */
public class ConstructorFlexibleMain {

    static void main() {
        Producto p = new Producto("  té  ");
        System.out.println("nombre=[" + p.nombre + "] precio=" + p.precio);
        Hierro hierro = new Hierro("clavo");
        System.out.println(hierro);
    }
}

class Producto {
    final String nombre;
    final double precio;

    Producto(String nombre) {
        String limpio = nombre.trim();
        this(limpio, 0.0);
    }

    Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }
}

class Material {
    final String tipo;

    Material(String tipo) {
        this.tipo = tipo;
    }
}

class Hierro extends Material {
    Hierro(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("nombre vacío");
        }
        super(nombre);
    }

    @Override
    public String toString() {
        return "Hierro[" + tipo + "]";
    }
}
