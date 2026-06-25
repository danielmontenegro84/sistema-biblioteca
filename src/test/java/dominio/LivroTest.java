package dominio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LivroTest {

    @Test
    void deveCriarLivroComDadosBasicos() {
        Armario armario = new Armario(100, "Armario 100");
        Prateleira prateleira = new Prateleira(101, armario);
        Usuario usuario = new Usuario("Biblioteca");

        Livro livro = new Livro("001", "APRENDA JAVA", true, prateleira, usuario);

        assertEquals("001", livro.getCodigo());
        assertEquals("APRENDA JAVA", livro.getTitulo());
        assertTrue(livro.isDisponivel());
        assertSame(prateleira, livro.getPrateleira());
        assertSame(usuario, livro.getUsuario());
    }

    @Test
    void deveAtualizarDisponibilidadeDoLivro() {
        Livro livro = new Livro("002", "APRENDA SQL", true, new Prateleira(102, new Armario(100, "Armario")));

        livro.setDisponivel(false);

        assertFalse(livro.getDisponivel());
    }
}
