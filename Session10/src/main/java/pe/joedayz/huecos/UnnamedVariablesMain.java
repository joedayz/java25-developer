package pe.joedayz.huecos;

import java.util.List;

/**
 * Variables y patrones sin nombre (JEP 456, desde Java 22).
 * _ cuando la sintaxis exige un nombre que no vas a usar.
 */
public class UnnamedVariablesMain {

    static void main() {
        int contador = 0;
        for (String _ : List.of("a", "b", "c")) {
            contador++;
        }
        System.out.println("elementos = " + contador);

        try {
            Integer.parseInt("no-es-numero");
        } catch (NumberFormatException _) {
            System.out.println("parseInt falló; no necesitamos el objeto excepción");
        }

        Object valor = new Punto(10, 99);
        if (valor instanceof Punto(int x, int _)) {
            System.out.println("solo x = " + x);
        }
    }

    record Punto(int x, int y) {}
}
