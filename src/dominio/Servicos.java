package dominio;

public class Servicos {
    
public void trocaLivroPrateleira(Livro livro, Prateleira novaPrateleira) {
    Prateleira prateleiraAtual = livro.getPrateleira();
    prateleiraAtual.removeLivro(livro);
    novaPrateleira.adicionaLivro(livro);
    livro.setPrateleira(novaPrateleira);
    }
}
