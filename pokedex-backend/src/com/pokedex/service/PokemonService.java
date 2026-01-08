package com.pokedex.service;

import com.pokedex.util.Cache;
import com.pokedex.util.JsonParser;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;

public class PokemonService {
    private final Cache cache = new Cache();
    private final HttpClient client = HttpClient.newHttpClient();
    private static final String API_URL = "https://pokeapi.co/api/v2/pokemon/";

    public String getPokemon(String name) {
        String key = name.toLowerCase().trim();
        String cached = cache.get(key);
        if (cached != null) {
            System.out.println("Serving from cache: " + key);
            return cached;
        }

        try {
            System.out.println("Fetching from API: " + API_URL + key);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL + key))
                    .header("User-Agent", "PokedexJava/1.0")
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 404) {
                System.out.println("404 Not Found for: " + key);
                return null;
            }

            if (response.statusCode() != 200) {
                System.out.println("Error status: " + response.statusCode());
                throw new RuntimeException("External API Error: " + response.statusCode());
            }

            String json = response.body();

            // Build our simplified response
            Map<String, Object> result = new HashMap<>();
            result.put("name", name);
            result.put("image", JsonParser.extractSprite(json));
            result.put("types", JsonParser.extractTypes(json));
            result.put("stats", JsonParser.extractStats(json));
            result.put("height", JsonParser.extractInt(json, "height"));
            result.put("weight", JsonParser.extractInt(json, "weight"));

            String resultJson = JsonParser.toJson(result);
            cache.put(key, resultJson);
            return resultJson;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getPokemonNames() {
        String key = "ALL_NAMES";
        String cached = cache.get(key);
        if (cached != null) {
            return cached;
        }

        try {
            // Fetch first 2000 pokemon to be safe and cover all
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://pokeapi.co/api/v2/pokemon?limit=2000"))
                    .header("User-Agent", "PokedexJava/1.0")
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                return "[]";
            }

            java.util.List<String> names = JsonParser.extractNamesList(response.body());

            // Manually build JSON array string
            StringBuilder json = new StringBuilder("[");
            for (int i = 0; i < names.size(); i++) {
                json.append("\"").append(names.get(i)).append("\"");
                if (i < names.size() - 1)
                    json.append(",");
            }
            json.append("]");
            String result = json.toString();

            cache.put(key, result);
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            return "[]";
        }
    }
}
