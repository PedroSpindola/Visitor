package org.example;

public class Gerente implements Membro {

    private int id;
    private String nome;
    private String setor;

    public Gerente(int id, String nome, String setor) {
        this.id = id;
        this.nome = nome;
        this.setor = setor;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getSetor() {
        return setor;
    }

    public String aceitar(Visitor visitor) {
        return visitor.exibirGerente(this);
    }
}
