package dominio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Date;

import org.junit.jupiter.api.Test;

class EmprestimoTest {

    @Test
    void deveRegistrarEmprestimoMarcandoLivrosComoIndisponiveis() {
        Usuario usuario = new Usuario("Jose");
        Livro livro1 = novoLivro("001");
        Livro livro2 = novoLivro("002");

        Emprestimo emprestimo = usuario.registraEmprestimo(new Date(), Arrays.asList(livro1, livro2));

        assertSame(usuario, emprestimo.getUsuario());
        assertEquals(2, emprestimo.listLivros().size());
        assertFalse(livro1.isDisponivel());
        assertFalse(livro2.isDisponivel());
        assertFalse(emprestimo.isDevolvido());
    }

    @Test
    void naoDeveAdicionarLivroJaIndisponivelAoEmprestimo() {
        Usuario usuario = new Usuario("Maria");
        Livro livro = novoLivro("003");
        livro.setDisponivel(false);

        Emprestimo emprestimo = usuario.registraEmprestimo(new Date(), Arrays.asList(livro));

        assertTrue(emprestimo.listLivros().isEmpty());
    }

    @Test
    void deveDevolverLivrosMarcandoEmprestimoComoFinalizado() {
        Usuario usuario = new Usuario("Ana");
        Livro livro = novoLivro("004");
        Emprestimo emprestimo = usuario.registraEmprestimo(new Date(), Arrays.asList(livro));

        Date dataDevolucao = new Date();
        emprestimo.devolveLivros(dataDevolucao);

        assertTrue(livro.isDisponivel());
        assertTrue(emprestimo.isDevolvido());
        assertSame(dataDevolucao, emprestimo.getDataDevolucao());
    }

    private Livro novoLivro(String codigo) {
        return new Livro(codigo, "Livro " + codigo, true, new Prateleira(101, new Armario(100, "Armario")));
    }
}
