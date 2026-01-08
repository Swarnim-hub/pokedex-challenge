package com.pokedex.api;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.pokedex.service.PokemonService;

import java.io.IOException;
import java.io.OutputStream;

public class PokemonHandler implements HttpHandler {
    private final PokemonService service = new PokemonService();

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        // CORS Headers
        exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, OPTIONS");
        exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");

        if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(204, -1);
            return;
        }

        if (!"GET".equalsIgnoreCase(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(405, -1);
            return;
        }

        String path = exchange.getRequestURI().getPath();
        // Expected: /api/pokemon/{name}
        String[] parts = path.split("/");
        // "", "api", "pokemon", "pikachu" -> length 4
        if (parts.length < 4) {
            sendResponse(exchange, 400, "{\"error\":\"Invalid request\"}");
            return;
        }

        String name = parts[3];
        String response = service.getPokemon(name);

        if (response == null) {
            sendResponse(exchange, 404, "{\"error\":\"Pokemon not found\"}");
        } else {
            sendResponse(exchange, 200, response);
        }
    }

    private void sendResponse(HttpExchange exchange, int code, String response) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        byte[] bytes = response.getBytes("UTF-8");
        exchange.sendResponseHeaders(code, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}
