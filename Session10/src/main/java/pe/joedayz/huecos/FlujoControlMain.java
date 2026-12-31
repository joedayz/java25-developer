package pe.joedayz.huecos;

/**
 * if/else, for, while, do-while. break/continue con etiqueta ya está en Session07/Goto.java.
 */
public class FlujoControlMain {

    static void main() {
        int precio = 12;

        if (precio < 5) {
            System.out.println("barato");
        } else if (precio < 10) {
            System.out.println("normal");
        } else {
            System.out.println("caro");
        }

        System.out.print("for: ");
        for (int i = 1; i <= 3; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.print("while: ");
        int n = 3;
        while (n > 0) {
            System.out.print(n + " ");
            n--;
        }
        System.out.println();

        System.out.print("do-while: ");
        int intentos = 0;
        do {
            intentos++;
            System.out.print(intentos + " ");
        } while (intentos < 3);
        System.out.println();

        System.out.print("foreach: ");
        for (String color : new String[]{"RED", "GREEN", "BLUE"}) {
            System.out.print(color + " ");
        }
        System.out.println();
    }
}
