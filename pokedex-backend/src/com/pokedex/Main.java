package com.pokedex;

import com.sun.net.httpserver.HttpServer;
import com.pokedex.api.PokemonHandler;
import java.io.IOException;
import java.net.InetSocketAddress;

public class Main {
    public static void main(String[] args) throws IOException {
        int port = 8080;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

        server.createContext("/api/pokemon", new PokemonHandler());
        server.createContext("/api/names", new com.pokedex.api.NamesHandler());
        server.setExecutor(null); // default executor

        System.out.println("Started Pokedex Server on port " + port);
        server.start();
    }
}
