package org.example;

import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Http {

    static void main() throws IOException, InterruptedException {


        HttpServer server = startLocalServer();
        URI uri = URI.create("http://localhost:" + server.getAddress().getPort() + "/index.html");
        Path path = Files.createTempDirectory("docs").resolve("index.html");

        // Java 21+: HttpClient es AutoCloseable
        try (HttpClient client = HttpClient.newHttpClient()) {
            HttpRequest req = HttpRequest.newBuilder(uri).GET().build();


            HttpResponse<Path> res = client.send(req, HttpResponse.BodyHandlers.ofFile(path));
            System.out.println(res.statusCode() + " -> " + Files.size(res.body()) + " bytes en " + path.getFileName());

            // Java 25: limitar el tamaño del cuerpo que se acepta
            var limited = HttpResponse.BodyHandlers.limiting(HttpResponse.BodyHandlers.ofString(), 1_000);
            try {
                client.send(req, limited);
            } catch (IOException e) {
                System.out.println("limiting: " + e.getMessage());
            }

            String small = client.send(req, HttpResponse.BodyHandlers.limiting(
                    HttpResponse.BodyHandlers.ofString(), 10_000)).body();
            System.out.println("con límite suficiente: " + small.length() + " caracteres");

        } finally {
            server.stop(0);
        }
    }

    private static HttpServer startLocalServer() throws IOException {
        byte[] html = ("<html><body>" + "<p>Java 25</p>".repeat(300) + "</body></html>")
                .getBytes(StandardCharsets.UTF_8);
        HttpServer server = HttpServer.create(new InetSocketAddress("localhost", 0), 0);
        server.createContext("/index.html", ex -> {
            ex.sendResponseHeaders(200, html.length);
            try (var out = ex.getResponseBody()) {
                out.write(html);
            }
        });
        server.start();
        return server;
    }
}
