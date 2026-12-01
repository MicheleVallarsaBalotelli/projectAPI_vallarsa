package api;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import model.Pokemon;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class apiClient {
    private static final String BASE_URL = "https://pokeapi.co/api/v2/pokemon/";
    private final HttpClient client;

    public apiClient() {
        // creazione un client HTTP
        this.client = HttpClient.newHttpClient();
    }

    public Pokemon scaricaPokemon(String inputUtente) {
        try {
            String parametro = URLEncoder.encode(inputUtente.trim().toLowerCase(), StandardCharsets.UTF_8);
            String urlCompleto = BASE_URL + parametro;

            // 1. richiesta GET
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(urlCompleto))
                    .GET()
                    .build();

            // 2. invio la richiesta e otteniamo la risposta
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());


            // 3. controllo status code HTTP
            if (response.statusCode() == 404) {
                return null;
            }

            if (response.statusCode() != 200) {
                System.out.println("Errore dal server PokéAPI. Codice HTTP: " + response.statusCode());
                return null;
            }

            // 4. parsing del JSON
            JsonObject root = JsonParser.parseString(response.body()).getAsJsonObject();

            int id = root.get("id").getAsInt();
            String nome = root.get("name").getAsString();

            JsonArray typesArray = root.getAsJsonArray("types");

            // estraggo tipo 1 (sempre presente in posizione 0)
            JsonObject primoElemento = typesArray.get(0).getAsJsonObject();
            String tipo1 = primoElemento.getAsJsonObject("type").get("name").getAsString();

            // Estraggo l'eventuale tipo 2 (presente solo se l'array ha almeno 2 elementi)
            String tipo2 = null;
            if (typesArray.size() > 1) {
                JsonObject secondoElemento = typesArray.get(1).getAsJsonObject();
                tipo2 = secondoElemento.getAsJsonObject("type").get("name").getAsString();
            }

            return new Pokemon(id, nome, tipo1, tipo2);

        } catch (IOException | InterruptedException e) {
            System.out.println("Errore di connessione di rete: " + e.getMessage());
            return null;
        }
    }
}