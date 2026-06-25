package dados;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import dominio.Livro;

class BibliotecaComponentIT {

    @Test
    void deveExecutarFluxoDeCadastroEmprestimoEDevolucaoDaBiblioteca() {
        BD bd = new BD();

        bd.criaUsuarios();
        bd.criaLivros();
        bd.criaEmprestimos();

        assertEquals(7, bd.listUsuarios.size());
        assertEquals(5, bd.listLivros.size());
        assertEquals(3, bd.listEmprestimos.size());
        assertTrue(bd.listLivros.stream().noneMatch(Livro::isDisponivel));

        bd.devolucaoEmprestimo();

        assertTrue(bd.listEmprestimos.get(0).isDevolvido());
        assertTrue(bd.listEmprestimos.get(1).isDevolvido());
        assertFalse(bd.listEmprestimos.get(2).isDevolvido());
        assertTrue(bd.listLivros.get(0).isDisponivel());
        assertFalse(bd.listLivros.get(2).isDisponivel());
    }
}
