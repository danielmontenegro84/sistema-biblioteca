package dominio;

import java.util.Arrays;
import java.util.List;
import java.util.Date;

import dominio.Armario;
import dominio.Emprestimo;
import dominio.Livro;
import dominio.Prateleira;
import dominio.Servicos;
import dominio.Usuario;

public class TestaProjeto {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// 1. Cadastrar Armário/Prateleiras.
        Armario armario1 = new Armario(100, "Armario 100");
        Prateleira prateleira101 = new Prateleira(101, armario1);
        Prateleira prateleira102 = new Prateleira(102, armario1);
        Prateleira prateleira103 = new Prateleira(103, armario1);
        System.out.println("Item 1)");
        System.out.println("Armario criado - número: " +  /*prateleiraLivro.getNumero() +
                " do ArmÃ¡rio "*/ + armario1.getNumero());
        for(Prateleira p: armario1.listPrateleira()) {
        	
        	System.out.println("Prateleira nº: " + p.getNumero() + " criada.");
        }

        // 2. Cadastrar Livro na Prateleira.
        Livro livro1 = new Livro("001", "FUNDAMENTOS DE PROGRAMAÇÃO EM JAVA", true, prateleira101);
        System.out.println("");
        System.out.println("Item 2)");
        System.out.println("Livro disponível na prateleira nº: " + prateleira101.getNumero());
        Livro livro2 = new Livro("002", "LINGUAGEM C", true, prateleira102);
        Livro livro3 = new Livro("003", "METODOLOGIAS ÁGEIS", true, prateleira103);
        Livro livro4 = new Livro("004", "APRENDA SQL", true, prateleira103);
        
        // 3. Cadastrar Usuario.
        Usuario usuario1 = new Usuario("José");
        Usuario usuario2 = new Usuario("Maria");
        Usuario usuario3 = new Usuario("João");
        Usuario usuario4 = new Usuario("Ana");
        System.out.println("");
        System.out.println("Item 3)");
        System.out.println("Novo usuário cadastrado: " + usuario1.getNome());
        System.out.println("Novo usuário cadastrado: " + usuario2.getNome());

        // 4. Registrar Emprestimo de Livros para Usuario.
        Emprestimo emprestimo1 = usuario1.registraEmprestimo(new Date(), Arrays.asList(livro1, livro2));
        System.out.println("");
        System.out.println("Item 4)");
        System.out.println("Data emprestimo: " + emprestimo1.getDataEmprestimo());
        System.out.println("Data emprestimo: " + emprestimo1.getDataDevolucao());

        // 5. Registrar devoluÃ§Ã£o dos Livros de um Emprestimo de um Usuario.
        emprestimo1.devolveLivros(new Date());
        System.out.println("");
        System.out.println("Item 5)");
        System.out.println("Livro devolvido.");
         
        // 6. Listar todos os Livros que estao disponiveis (Codigo, Titulo).
        //public Livro(String codigo, String titulo, boolean disponivel, Prateleira prateleiraNum)
        //Livro livro1 = new Livro("50B", "Fundamentos de Programação em Java", true, 101);
        
        List<Livro> livrosDisponiveis = usuario1.listLivrosDisponiveis();
        for (Livro livro : livrosDisponiveis) {
            System.out.println("Livro disponivel: " + livro.getCodigo() + " - " + livro.getTitulo());
        }        
		 
        // 7. Pesquisar um Livro por Codigo.
        Livro livroEncontrado = usuario1.pesquisaLivro("001");
        if (livroEncontrado != null) {
            Prateleira prateleiraLivro = livroEncontrado.getPrateleira();
            Armario armarioLivro = prateleiraLivro.getArmario();
            System.out.println("");
            System.out.println("Item 7)");
            System.out.println("Livro encontrado na Prateleira " + prateleiraLivro.getNumero() +
                    " do Armario " + armarioLivro.getNumero());
        } else {
            System.out.println("Livro nÃ£o encontrado.");
        }

        // 8. Listar todos os Livros que nÃ£o estÃ£o disponÃ­veis.
        List<Livro> livrosNaoDisponiveis = usuario1.listLivrosNaoDisponiveis();
        for (Livro livro : livrosNaoDisponiveis) {
            Usuario usuarioComLivro = livro.getUsuario();
            System.out.println("Livro em posse de " + usuarioComLivro.getNome() +
                    ": " + livro.getCodigo() + " - " + livro.getTitulo());
        }

        // 9. Gerar um relatÃ³rio de todos os EmprÃ©stimos ativos.
        List<Emprestimo> emprestimosAtivos = usuario1.gerarRelatorioEmprestimosAtivos();
        for (Emprestimo emprestimo : emprestimosAtivos) {
            System.out.println("EmprÃ©stimo ativo: Data de EmprÃ©stimo: " + emprestimo.getDataEmprestimo() +
                    ", Nome do UsuÃ¡rio: " + emprestimo.getUsuario().getNome());
            for (Livro livro : emprestimo.listLivros()) {
                System.out.println("  Livro: " + livro.getCodigo() + " - " + livro.getTitulo());
            }
        }
        /*
        // 10. Trocar um Livro de Prateleira.
        Prateleira novaPrateleira = new Prateleira(103, armario1);
        Servicos.trocaLivroPrateleira(livro1, novaPrateleira);        

        // Verifique e teste todas as outras funcionalidades que vocÃª deseja implementar...
		*/
	}

}
