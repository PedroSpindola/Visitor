package org.example;

public class RelatorioVisitor implements Visitor {

    public String exibir(Membro membro) {
        return membro.aceitar(this);
    }

    @Override
    public String exibirDiretor(Diretor diretor) {
        return "Diretor{" +
                "id=" + diretor.getId() +
                ", nome='" + diretor.getNome() + '\'' +
                ", departamento=" + diretor.getNomeDepartamento() +
                '}';
    }

    @Override
    public String exibirGerente(Gerente gerente) {
        return "Gerente{" +
                "id=" + gerente.getId() +
                ", nome='" + gerente.getNome() + '\'' +
                ", setor='" + gerente.getSetor() + '\'' +
                '}';
    }

    @Override
    public String exibirOperacional(Operacional operacional) {
        return "Operacional{" +
                "id=" + operacional.getId() +
                ", nome='" + operacional.getNome() + '\'' +
                ", salario=" + operacional.getSalario() +
                '}';
    }
}
