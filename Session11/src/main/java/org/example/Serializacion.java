package org.example;

import java.io.*;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Serializacion {


    static class Product implements Serializable {
        @Serial
        private static final long serialVersionUID = 1L;
        private final String name;
        private final BigDecimal price;
        private transient String hash;

        Product(String name, String price) {
            this.name = name;
            this.price = new BigDecimal(price);
            this.hash = generateHash(name + price);
        }

        @Serial
        private void writeObject(ObjectOutputStream out) throws IOException {
            out.defaultWriteObject();
            out.writeObject(Instant.now());
        }

        @Serial
        private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
            in.defaultReadObject();
            Instant writtenAt = (Instant) in.readObject();
            hash = generateHash(name + price);
            System.out.println("  readObject: " + name + " escrito en " + writtenAt);
        }

        @Override
        public String toString() {
            return name + " " + price + " hash=" + (hash == null ? null : hash.substring(0, 8));
        }





    }

    static class PriceList implements Serializable {
        @Serial
        private static final long serialVersionUID = 1L;

        private final LocalDate date;
        private final List<Product> items = new ArrayList<>();

        PriceList(LocalDate date) {
            this.date = date;
        }

        void addItem(Product p) {
            items.add(p);
        }

        @Override
        public String toString() {
            return date + " " + items;
        }
    }


    static String generateHash(Object obj) {
        try (var bytes = new ByteArrayOutputStream();
             var out = new ObjectOutputStream(bytes)) {
            out.writeObject(obj);
            out.flush();
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            return new BigInteger(1, md.digest(bytes.toByteArray())).toString(16);
        } catch (IOException | NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    record Drink(String name, BigDecimal price) implements Serializable {
        Drink {
            System.out.println("  constructor canónico: " + name);
            if (price.signum() < 0) {
                throw new IllegalArgumentException("precio negativo");
            }
        }
    }

    static byte[] serialize(Object obj)throws  IOException {
        var bytes = new ByteArrayOutputStream();
        try(var out = new ObjectOutputStream(bytes)) {
            out.writeObject(obj);
        }
        return bytes.toByteArray();
    }

    static void main() throws IOException, ClassNotFoundException {
        PriceList list = new PriceList(LocalDate.of(2026, 10, 14));
        list.addItem(new Product("Tea", "1.99"));
        list.addItem(new Product("Cake", "3.50"));

        Path swap = Files.createTempFile("swap", ".ser");
        try (var out = new ObjectOutputStream(Files.newOutputStream(swap))) {
            out.writeObject(list);
        }
        list = null;
        try (var in = new ObjectInputStream(Files.newInputStream(swap))) {
            list = (PriceList) in.readObject();
        }
        System.out.println("leído: " + list);


        // Records: la deserialización pasa por el constructor canónico
        byte[] ok = serialize(new Drink("Tea", new BigDecimal("1.99")));
        try (var in = new ObjectInputStream(new ByteArrayInputStream(ok))) {
            System.out.println("record: " + in.readObject());
        }
    }
}
