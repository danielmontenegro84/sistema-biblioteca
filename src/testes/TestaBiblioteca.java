package testes;

import dominio.*;
import telas.*;
//import dados.BD;
import java.util.List;
import java.util.Date;
import java.util.ArrayList;
import java.util.Calendar;

public class TestaBiblioteca {

	public static void main(String[] args) {
		
		// 1. Cadastrar Armário/Prateleiras.
        Armario armario1 = new Armario(100, "Armário 100");
        System.out.println("Item 1)");
        Prateleira prateleira101 = new Prateleira(101, armario1);
        Prateleira prateleira102 = new Prateleira(102, armario1);
        Prateleira prateleira103 = new Prateleira(103, armario1);
        Prateleira prateleira104 = new Prateleira(104, armario1);
        System.out.println("Armario criado - número: " +  /*prateleiraLivro.getNumero() +
                " do ArmÃ¡rio "*/ + armario1.getNumero());
        for(Prateleira p: armario1.listPrateleira()) {
        	
        	System.out.println("Prateleira nº: " + p.getNumero() + " criada.");
        }

        // 2. Cadastrar Livro na Prateleira.
        Livro livro1 = new Livro("001", "APRENDA JAVA", true, prateleira101);
        Livro livro2 = new Livro("002", "APRENDA SQL", true, prateleira102);
        Livro livro3 = new Livro("003", "COMEÇANDO A PROGRAMAR EM C", true, prateleira103);
        Livro livro4 = new Livro("004", "ENGENHARIA DE SOFTWARE I E II", true, prateleira104);
        //Livro 
        System.out.println("");
        System.out.println("Item 2)");
        System.out.println("Livro disponível na prateleira nº: " + prateleira101.getNumero());
        // 2.1 Criar a Lista de Livros da Biblioteca.                

        // 3. Cadastrar Usuário.
        Usuario usuario1 = new Usuario("José");
        Usuario usuario2 = new Usuario("Maria");
        Usuario usuario3 = new Usuario("João");
        Usuario usuario4 = new Usuario("Ana");
        System.out.println("");
        System.out.println("Item 3)");
        System.out.println("Novo usuario/a cadastrado: " + usuario1.getNome());
        System.out.println("Novo usuario/a cadastrado: " + usuario2.getNome());
        
        // 4. Registrar Emprestimo de Livros para Usuario.
        /*Emprestimo emprestimo1 = usuario1.registraEmprestimo(new Date(), List.of(livro1, livro2));
        System.out.println("");
        System.out.println("Item 4)");
        System.out.println("Data emprestimo: " + emprestimo1.getDataEmprestimo());
        System.out.println("Data devolução: " + emprestimo1.getDataDevolucao());*/
        
        // 4. Registrar Emprestimo de Livros para Usuario.
        List <Livro> livrosLocados = new ArrayList <Livro>();
        livrosLocados.add(livro1);
        livrosLocados.add(livro2);
        //livros.add(livro3);
        //livros.add(livro4);
        
        List <Livro> livrosLocados2 = new ArrayList <Livro>();
        livrosLocados2.add(livro3);
                
        Emprestimo emprestimo1 = usuario1.registraEmprestimo(new Date(), livrosLocados);
        usuario1.quantLivrosJahEmprestados();
        
        Emprestimo emprestimo2 = usuario2.registraEmprestimo(new Date(), livrosLocados2);
        usuario2.quantLivrosJahEmprestados();        
        
        //Emprestimo emprestimo1 = usuario1.registraEmprestimo(new Date(), List.of(livro1, livro2));
        // Incrementa em 7 dias na data de empréstimo
        
        /*
        Date dataDevolucao = emprestimo1.getDataEmprestimo();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(dataDevolucao);
        calendar.add(Calendar.DAY_OF_MONTH, 7);
        emprestimo1.devolveLivros(calendar.getTime());
        */
        
        // Impressão das datas
        System.out.println("");
        System.out.println("Item 4)");
        System.out.println("Data empréstimo: " + emprestimo1.getDataEmprestimo());
        System.out.println("Nome do usuário: " + usuario1.getNome());
        //System.out.println("Data devolução: " + emprestimo1.getDataDevolucao());
        System.out.println("Livros emprestados: " + emprestimo1.listLivros());
        System.out.println(livro1.getDisponivel());
        /* 2º emprestimo */
        System.out.println("Data empréstimo: " + emprestimo2.getDataEmprestimo());
        System.out.println("Nome do usuário: " + usuario2.getNome());
        System.out.println("Livros emprestados: " + emprestimo2.listLivros());
        System.out.println(livro4.getDisponivel());

        /*
        // 5. Listar empréstimos pendentes do usuário e dar baixa em um empréstimo.
        System.out.println("");
        System.out.println("Item 5)");        
        TelaBiblioteca1.listarEmprestimosPendentes(usuario1);
        TelaBiblioteca1.darBaixaEmprestimo(usuario1, "001");
        */
        
        // 5. Registrar devolução dos livros de um empréstimo de um usuário.
        
        // Incrementa em 7 dias na data de empréstimo
        /*calendar = Calendar.getInstance();
        calendar.setTime(dataDevolucao);
        calendar.add(Calendar.DAY_OF_MONTH, 7);
        emprestimo1.devolveLivros(calendar.getTime());*/
        //emprestimo1 = usuario1.devolveLivros(dataDevolucao, emprestimo1);
        //emprestimo1.isDevolvido();
        //emprestimo1.devolveLivros(dataDevolucao);
        // Como se faz isso iterando uma lista..?
        //livro1.isDisponivel();
        //livro2.isDisponivel();
        //livro3.isDisponivel();
        // Impressão das datas
        System.out.println("");
        System.out.println("Item 5)");
        usuario1.devolveLivros(new Date(), emprestimo1);
        System.out.println(livro1.getDisponivel());
        //System.out.println(livro2.getDisponivel());
        //Imprimir a lista dos livros disponíveis                
        
        /*System.out.println("Data empréstimo: " + emprestimo1.getDataEmprestimo());*/
        //System.out.println("Nome do usuário: " + usuario1.getNome());
        //System.out.println("Data devolução: " + emprestimo1.getDataDevolucao());  
                        
        // 6. Listar todos os Livros que estão disponíveis.
        System.out.println("");
        System.out.println("Item 6)");
        List <Livro> listaLivrosDisponiveis = new ArrayList <Livro>();
        listaLivrosDisponiveis.add(livro1);
        listaLivrosDisponiveis.add(livro2);
        //listaLivrosDisponiveis.add(livro3);
        listaLivrosDisponiveis.add(livro4);
        for(Livro l : listaLivrosDisponiveis) {
        	System.out.println("O livro " + l.getTitulo() + " está disponível: " + l.getDisponivel());
        }
        /*
        if(livro1.getDisponivel() == true) {
        	System.out.println("O livro " + livro1.getTitulo() + " está disponível.");
        }
        else {
        	System.out.println("O livro " + livro1.getTitulo() + " não está disponível.");
        }
        if(livro2.getDisponivel() == true) {
        	System.out.println("O livro " + livro2.getTitulo() + " está disponíve.l");
        }
        else {
        	System.out.println("O livro " + livro2.getTitulo() + " não está disponível.");
        }
        if(livro3.getDisponivel() == true) {
        	System.out.println("O livro " + livro3.getTitulo() + " está disponível.");
        }
        if(livro4.getDisponivel() == true) {
        	System.out.println("O livro " + livro4.getTitulo() + " está disponível.")
        }
        */
        /*        
        //public protected boolean isDevolvido()
        List<Livro> livrosDisponiveis = livrosDisponiveis.getDisponivel(true);
        for (Livro livro : livrosDisponiveis) {
            System.out.println("Livro disponível: " + livro.getCodigo() + " - " + livro.getTitulo());
        }
        */
        
        // 7. Pesquisar um livro por código, se estiver disponível, indicar em
        // qual prateleira de qual armário.
        System.out.println("");
        System.out.println("Item 7)");
        /*
        String livroPesquisado = livro1.getCodigo();
        System.out.println(livroPesquisado);
                        if(livro1.isDisponivel() == true) {
        System.out.println("O livro " + livroPesquisado + " está disponível");
        System.out.println("Diponível na prateleira " + livroPesquisado);
        System.out.println("");
        */
        Livro livroEncontrado = usuario1.pesquisaLivro("001");
        if (livroEncontrado != null) {
            Prateleira prateleiraLivro = livroEncontrado.getPrateleira();
            Armario armarioLivro = prateleiraLivro.getArmario();
            System.out.println("Livro encontrado na Prateleira " + prateleiraLivro.getNumero() +
                    " do Armario " + armarioLivro.getNumero());
        } else {
            System.out.println("Livro nÃ£o encontrado.");
        }
        
        /*
        System.out.println("");
        System.out.println("Item 7)");
        String e;
        e = emprestimo1.toString();
        System.out.println(e);
        */
        
        //8. Listar todos os livros que não estão disponíveis (código, título). 
        // Mostrar também o nome do usuário que está com o livro.
        System.out.println("");
        System.out.println("Item 8)");
        //Emprestimo.listarLivrosNaoDisponiveis(usuario1);
        List <Livro> livrosDisponiveis = new ArrayList <Livro>();
        livrosDisponiveis.add(livro1);
        livrosDisponiveis.add(livro2);
        livrosDisponiveis.add(livro3);
        livrosDisponiveis.add(livro4);
        
        for (Livro l : livrosDisponiveis) {
        	if(l.isDisponivel() == false) {
        		System.out.println("O livro " + l.getTitulo() + ", código: " + l.getCodigo() + ", não está disponível");
        		System.out.println("Em posse do/a usuario/a: " + l.getUsuario());
        	}
        }
        
        //9. Gerar um relatório de todos os Empréstimos ativos, ou seja, 
        // os Emprestimos que ainda não foram
        //entregues (mostrar Data Emprestimo, Nome Usuario, Codigo e Titulo dos livros).
        System.out.println("");
        System.out.println("Item 9)");
        System.out.println(livro3.toString());
        
        /*BD bd = new BD();
        for (Livro l : bd.listLivros) {
        	if(l.isDisponivel() == false) {
        		System.out.println("O livro " + l.getTitulo() + " não está disponível.");
        		System.out.println("Está em posse do usuário " + l.getUsuario());
        	}
		}*/        
        
        //10. Trocar um Livro de Prateleira.
        System.out.println("");
        System.out.println("Item 10)");
        System.out.println("Livro " + livro1.getTitulo() + "está na prateleira " + livro1.getPrateleira());
        //System.out.println(livro1.getPrateleira().getClass());
        /*
        Servicos servicos = new Servicos();
        servicos.trocaLivroPrateleira(livro1, prateleira102);
        System.out.println("Esse livro foi trocado de prateleira");
        System.out.println("Agora está na prateleira " + livro1.getPrateleira());
        */    
    }

}


