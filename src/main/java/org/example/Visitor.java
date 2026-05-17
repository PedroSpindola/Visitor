package org.example;

public interface Visitor {
    String exibirDiretor(Diretor diretor);
    String exibirGerente(Gerente gerente);
    String exibirOperacional(Operacional operacional);
}
