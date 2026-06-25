package dominio;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ServicosTest {

    @Test
    void deveTrocarLivroDePrateleira() {
        Armario armario = new Armario(100, "Armario 100");
        Prateleira origem = new Prateleira(101, armario);
        Prateleira destino = new Prateleira(102, armario);
        Livro livro = new Livro("001", "APRENDA JAVA", true, origem);
        origem.adicionaLivro(livro);

        new Servicos().trocaLivroPrateleira(livro, destino);

        assertSame(destino, livro.getPrateleira());
        assertFalse(origem.getLivros().contains(livro));
        assertTrue(destino.getLivros().contains(livro));
    }
}
