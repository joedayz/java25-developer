package org.example.assertions;

public class AssertionExample {
    public static void main(String[] args) {
        int number = 10;
        assert number > 0 : "El número no es positivo";
        System.out.println("Número válido: " + number);

        int result = calculateSquare(4);
        assert result == 16 : "El cálculo del cuadrado es incorrecto";
        System.out.println("El cálculo es correcto: " + result);

        java.util.Set<String> values = new java.util.HashSet<>();
        String value = "acme";
        values.add(value);
        boolean added = values.add(value);
        assert added : "Value " + value + " already exists in the set";
    }

    private static int calculateSquare(int x) {
        return x * x;
    }
}
