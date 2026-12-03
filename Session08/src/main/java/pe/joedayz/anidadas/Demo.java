package pe.joedayz.anidadas;

import java.util.ArrayList;
import java.util.List;

public class Demo {
    static void main() {
        Pedido.Envio rapido = new Pedido.Envio("Rápido");
        IO.println(rapido);

        Pedido ana = new Pedido();
        Pedido luis = new Pedido();
        ana.agregar("Café", 2);
        luis.agregar("Té", 1);

        IO.println("ana " + ana.detalle());
        IO.println("luis " + luis.detalle());
        IO.println("tope " + Pedido.Item.TOPE);
        IO.println(ana.impuesto("Lima"));

        Pedido enLinea = new Pedido() {
            @Override
            public String etiqueta() {
                return "en línea";
            }
        };

        IO.println(ana.etiqueta());
        IO.println(enLinea.etiqueta());
    }

}

class Pedido{

    private final List<Item> items = new ArrayList<>();
    private static int creados;

    public static class Envio{
        private final String modo;

        Envio(String modo){
            this.modo = modo;
            creados++;
        }
        public String toString(){
            return modo + " #" + creados;
        }
    }

    public void agregar(String nombre, int cantidad) {
        items.add(new Item(nombre, cantidad));
    }

    public String detalle() {
        return items.toString();
    }
    public String etiqueta() {
        return "en tienda";
    }

    public String impuesto(final String lugar) {
        record Tasa(String lugar, int porciento){}

        class Calculadora{
            int total(){
                int base = items.stream().mapToInt(Item::cantidad).sum();
                return base * new Tasa(lugar, 18).porciento();
            }
        }
        return lugar + " " + new Calculadora().total();
    }


    class Item{
        static final int TOPE = 99;
        private final String nombre;
        private final int cantidad;

        private Item(String nombre, int cantidad) {
            this.nombre = nombre;
            this.cantidad = cantidad;
        }
        int cantidad() {
            return cantidad;
        }

        public String toString() {
            return nombre + " x" + cantidad;
        }
    }
}
