package com.petshop;

public abstract class Animal {
    private int id;
    private String nome;
    private int idade;

    public Animal(int id, String nome, int idade) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public int getIdade() { return idade; }

    public void setNome(String nome) { this.nome = nome; }
    public void setIdade(int idade) { this.idade = idade; }

    // POLIMORFISMO → cada animal faz um som diferente
    public abstract void emitirSom();

    @Override
    public String toString() {
        return "ID: " + id + " | Nome: " + nome + " | Idade: " + idade;
    }
}
