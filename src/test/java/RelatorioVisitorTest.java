import org.example.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RelatorioVisitorTest {

    @Test
    void deveExibirDiretor() {
        Diretor diretor = new Diretor(1, "Ana", new Departamento("Sistemas de Informação"));

        RelatorioVisitor visitor = new RelatorioVisitor();
        assertEquals("Diretor{id=1, nome='Ana', departamento=Sistemas de Informação}", visitor.exibir(diretor));
    }

    @Test
    void deveExibirGerente() {
        Gerente gerente = new Gerente(1, "Maria", "Desenvolvimento");

        RelatorioVisitor visitor = new RelatorioVisitor();
        assertEquals("Gerente{id=1, nome='Maria', setor='Desenvolvimento'}", visitor.exibir(gerente));
    }

    @Test
    void deveExibirOperacional() {
        Operacional operacional = new Operacional(1, "Pedro", 5000.0f);

        RelatorioVisitor visitor = new RelatorioVisitor();
        assertEquals("Operacional{id=1, nome='Pedro', salario=5000.0}", visitor.exibir(operacional));
    }
}
