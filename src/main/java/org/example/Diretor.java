package org.example;

public class Diretor implements Membro {

    private int id;
    private String nome;
    private Departamento departamento;

    public Diretor(int id, String nome, Departamento departamento) {
        this.id = id;
        this.nome = nome;
        this.departamento = departamento;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getNomeDepartamento() {
        return this.departamento.getNome();
    }

    public String aceitar(Visitor visitor) {
        return visitor.exibirDiretor(this);
    }
}