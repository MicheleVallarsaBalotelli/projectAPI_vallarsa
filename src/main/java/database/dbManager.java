package database;

import model.Pokemon;
import java.sql.*;

public class dbManager {
    private static final String DB_URL = "jdbc:sqlite:pokedex.db";

    public dbManager() {
        creaTabellaSeNonEsiste();
    }

    private void creaTabellaSeNonEsiste() {
        String sql = """
                CREATE TABLE IF NOT EXISTS pokemon (
                    id INTEGER PRIMARY KEY,
                    nome TEXT NOT NULL,
                    tipo1 TEXT NOT NULL,
                    tipo2 TEXT
                );
                """;

        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Errore nella creazione della tabella: " + e.getMessage());
        }
    }

    public Pokemon cercaPokemon(String inputUtente) {
        String sql = "SELECT id, nome, tipo1, tipo2 FROM pokemon WHERE id = ? OR LOWER(nome) = LOWER(?)";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            int idCercato = -1;
            try {
                idCercato = Integer.parseInt(inputUtente.trim());
            } catch (NumberFormatException ignored) {
            }

            pstmt.setInt(1, idCercato);
            pstmt.setString(2, inputUtente.trim());

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String tipo1 = rs.getString("tipo1");
                String tipo2 = rs.getString("tipo2");
                return new Pokemon(id, nome, tipo1, tipo2);
            }

        } catch (SQLException e) {
            System.out.println("Errore durante la ricerca nel DB: " + e.getMessage());
        }

        return null;
    }

    public void salvaPokemon(Pokemon p) {
        String sql = "INSERT OR IGNORE INTO pokemon (id, nome, tipo1, tipo2) VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, p.getId());
            pstmt.setString(2, p.getNome());
            pstmt.setString(3, p.getTipo1());
            pstmt.setString(4, p.getTipo2());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Errore durante il salvataggio nel DB: " + e.getMessage());
        }
    }
}