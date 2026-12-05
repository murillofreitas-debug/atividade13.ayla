package br.ufpb.agenda;

import java.util.Objects;

public class Contato {
    private String nome;
    private Endereco endereco;

    public Contato() {
    }

    public Contato(String nome, Endereco endereco) {
        this.nome = nome;
        this.endereco = endereco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    @Override
    public String toString() {
        return "Contato{nome='" + nome + "', endereco=" + endereco + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Contato)) return false;
        Contato contato = (Contato) obj;
        return Objects.equals(nome, contato.nome) &&
                Objects.equals(endereco, contato.endereco);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, endereco);
    }
}