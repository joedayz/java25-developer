package pe.joedayz.huecos;

/**
 * Wrapper Boolean y el cache de Integer: == compara identidad, equals compara valor.
 * Integer.valueOf(127) reutiliza instancia; 128 crea otra.
 */
public class WrappersBooleanCacheMain {

    static void main() {
        boolean primitivo = true;
        Boolean boxed = primitivo;
        Boolean desdeTexto = Boolean.valueOf("true");
        Boolean desdeLiteral = Boolean.TRUE;

        System.out.println("unboxing: " + boxed);
        System.out.println("Boolean.TRUE == desdeTexto : " + (desdeLiteral == desdeTexto));
        System.out.println("TRUE.equals(desdeTexto)    : " + desdeLiteral.equals(desdeTexto));

        Integer a = 127;
        Integer b = 127;
        Integer c = 128;
        Integer d = 128;
        System.out.println("127 == 127 (cache) : " + (a == b));
        System.out.println("128 == 128 (nuevos): " + (c == d));
        System.out.println("128 equals 128     : " + c.equals(d));
    }
}
