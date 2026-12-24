package org.example.flujos;

import java.io.IOException;
import java.nio.file.NoSuchFileException;

public class Flujo {

    enum Escenario { NINGUNA, RUNTIME, NO_SUCH_FILE, CUALQUIERA }

    static Escenario escenario;
    static StringBuilder traza;

    static void a() throws IOException {
        traza.append("a ");
        switch (escenario) {
            case RUNTIME -> throw new NullPointerException();
            case NO_SUCH_FILE -> throw new NoSuchFileException("x");
            case CUALQUIERA -> throw new IOException();
            default -> { }
        }
    }

    static void b() { traza.append("b "); }
    static void c() { traza.append("c "); }
    static void d() { traza.append("d "); }
    static void e() { traza.append("e "); }
    static void f() { traza.append("f "); }

    static void doThings() {
        try {
            a();
            b();
        } catch (NoSuchFileException x) {
            c();
        } catch (IOException y) {
            d();
        } finally {
            e();
        }
        f();
    }
    static void doThingsGeneric() {
        try {
            a();
            b();
        } catch (NoSuchFileException x) {
            c();
        } catch (Exception y) {
            d();
            return;
        } finally {
            e();
        }
        f();
    }


    static void main() {

        for(Escenario s: Escenario.values()){
            escenario = s;
            traza = new StringBuilder();
           try{
               if(s == Escenario.CUALQUIERA){
                   doThingsGeneric();
               }else{
                   doThings();
               }
           }catch(RuntimeException ex){
               traza.append("-> sin capturar: ").append(ex.getClass().getSimpleName());
           }
            System.out.println(s + ": " + traza);
        }

    }

}
