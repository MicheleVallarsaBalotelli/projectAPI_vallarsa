package org.example;

import api.apiClient;
import database.dbManager;
import model.Pokemon;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        dbManager db = new dbManager();
        apiClient api = new apiClient();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("\nInserisci il nome o l'id di un Pokémon ('esci' per terminare): ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("esci")) {
                System.out.println("Chiusura del programma...");
                break;
            }

            if (input.isEmpty()) {
                System.out.println("Inserisci un valore valido.");
                continue;
            }

            // controllo nel database
            Pokemon pokemon = db.cercaPokemon(input);

            if (pokemon != null) {
                System.out.println("[dal db locale] " + pokemon);
            } else {

                // non presente nel db
                System.out.println("Non trovato nel db locale. Ricerca su PokéAPI in corso...");
                pokemon = api.scaricaPokemon(input);

                if (pokemon != null) {
                    // salvo nel db per le ricerche future e stampo
                    db.salvaPokemon(pokemon);
                    System.out.println("[scaricato dalla rete e salvato] " + pokemon);
                } else {
                    System.out.println("Nessun Pokémon trovato con nome o ID: " + input);
                }
            }
        }

        scanner.close();
    }
}