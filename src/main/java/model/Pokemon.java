package model;

public class Pokemon {
    private int id;
    private String nome;
    private String tipo1;
    private String tipo2; // può essere null se il Pokémon ha un solo tipo

    public Pokemon(int id, String nome, String tipo1, String tipo2) {
        this.id = id;
        this.nome = nome;
        this.tipo1 = tipo1;
        this.tipo2 = tipo2;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getTipo1() {
        return tipo1;
    }

    public String getTipo2() {
        return tipo2;
    }

    @Override
    public String toString() {
        if (tipo2 != null && !tipo2.isEmpty()) {
            return "Pokémon " + id + " - " + nome + " [Tipi: " + tipo1 + " / " + tipo2 + "]";
        }
        return "Pokémon " + id + " - " + nome + " [Tipo: " + tipo1 + "]";
    }
}