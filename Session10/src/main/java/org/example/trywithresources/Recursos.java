package org.example.trywithresources;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;

public class Recursos {

    static class SomeResource implements AutoCloseable {

        public void doThings(boolean error) throws Exception {
            if (error) {
                throw new Exception("Action failed");
            }
        }

        @Override
        public void close() throws Exception {
            System.out.println("Closing resource");
        }
    }

    public static void main(String[] args) throws IOException {

        try(SomeResource r = new SomeResource()){
            r.doThings(true);
        }catch (Exception e){
            System.out.println("principal: " + e.getMessage());
            for(Throwable suppressed : e.getSuppressed()){
                System.out.println("suppressed: " + suppressed.getMessage());
            }
        }

        BufferedReader in = new BufferedReader(new StringReader("línea 1\nlínea 2"));
        try (in) {
            System.out.println("Java 9+: " + in.readLine());
        }



        try (var reader = new StringReader("todo\nel\ntexto")) {
            System.out.println("Java 25 readAllLines: " + reader.readAllLines());
        }

    }
}
