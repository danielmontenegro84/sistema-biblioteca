package dominio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Date;

import org.junit.jupiter.api.Test;

class UsuarioTest {

    @Test
    void deveContabilizarLivrosJaEmprestados() {
        Usuario usuario = new Usuario("Joao");
        Livro livro1 = novoLivro("001");
        Livro livro2 = novoLivro("002");

        usuario.registraEmprestimo(new Date(), Arrays.asList(livro1, livro2));

        assertEquals(2, usuario.quantLivrosJahEmprestados());
    }

    @Test
    void devePesquisarLivroPorCodigoNosEmprestimosDoUsuario() {
        Usuario usuario = new Usuario("Raquel");
        Livro livro = novoLivro("010");
        usuario.registraEmprestimo(new Date(), Arrays.asList(livro));

        assertSame(livro, usuario.pesquisaLivro("010"));
        assertNull(usuario.pesquisaLivro("999"));
    }

    @Test
    void deveListarSomenteEmprestimosAtivos() {
        Usuario usuario = new Usuario("Isaias");
        Emprestimo ativo = usuario.registraEmprestimo(new Date(), Arrays.asList(novoLivro("020")));
        Emprestimo devolvido = usuario.registraEmprestimo(new Date(), Arrays.asList(novoLivro("021")));
        devolvido.devolveLivros(new Date());

        assertEquals(1, usuario.gerarRelatorioEmprestimosAtivos().size());
        assertSame(ativo, usuario.gerarRelatorioEmprestimosAtivos().get(0));
    }

    @Test
    void deveListarLivrosNaoDisponiveis() {
        Usuario usuario = new Usuario("Marina");
        Livro livro = novoLivro("030");
        usuario.registraEmprestimo(new Date(), Arrays.asList(livro));

        assertTrue(usuario.listLivrosNaoDisponiveis().contains(livro));
    }

    private Livro novoLivro(String codigo) {
        return new Livro(codigo, "Livro " + codigo, true, new Prateleira(101, new Armario(100, "Armario")));
    }
}
