package telas;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;
import dados.BD;

import dominio.*;

public class TelaBiblioteca1 {
	
	// Atributo para fazer leitura pelo teclado.
    private Scanner scan = new Scanner(System.in);
	
	// (Re)instanciando usuarios da Biblioteca.
	Usuario usuario1 = new Usuario("");
	
	// instancia da classe BD
	BD bd = new BD();
	List <String> nomeUsuarios = new ArrayList<>();
	
	// Método para setar o nome do Usuario de acordo com a Lista.
	public void leNome() {
		boolean testaNome = false;
		System.out.println("Digite o nome do usuário: ");
		String s = scan.nextLine();
		if (usuario1 == null) {
	    	throw new RuntimeException("Erro: usuario null.");
	    }
	    else {
	    	
	    	for(Usuario usuario : bd.listUsuarios) {
	    		if(s.equalsIgnoreCase(usuario.getNome()))
	    			testaNome = true;
	    			System.out.println("Nome: " + usuario + ". Usuario encontrado.");
	    			break;
	    	}
	    }
		if (!testaNome) {
            throw new RuntimeException("Erro: usuário não encontrado.");
        }
	}
	
	public void registraCodAcervo(String cod) {
		List <Livro> acervoCodBiblioteca = new ArrayList <Livro>();
		System.out.println("Digite o codigo do livro");
		if (cod != "") {
			throw new RuntimeException("Erro: codigo invalido.");
		}
		else {
			
		}
	}
	
	// Registra emprestimos do Usuario
	public void leEmprestimosUsuario() {
		System.out.println("Digite o livro que o usuário está retirando");
		
	}
	
    
    /*
	public void setUsuario(Usuario usuario){
	    if (usuario == null) {
	    	throw new RuntimeException("Erro: usuario null.");
	    }
	    else if ((usuario != usuario1) || (usuario != usuario2)) {
	    	throw new RuntimeException("Erro: usuario nao encontrado.");
	    }
	    else {
	    	this.usuario = usuario;
	    }
  	}
	*/
	public Usuario getUsuario() {
		return usuario1;
	}
	
	public void imprimeListaUsuarios() {
		if (bd.listUsuarios.isEmpty()) {
	        System.out.println("A lista de usuários está vazia.");
	    } else {
	        for (Usuario u : bd.listUsuarios) {
	            System.out.println("Nome usuário: " + u);
	        }
	    }
	}
	
	// Método para ler o nome do usuario (dentro tem o setNomeUsuario da Classe Usuario)
	/*
	public void leNome() {
		System.out.println("Digite o nome do usuário: ");
		String s = scan.nextLine();
		usuario.setNomeUsuario(s);
	}
	*/
	/*
	private static final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    private static final Scanner scanner = new Scanner(System.in);

    public static void listarEmprestimosPendentes(Usuario usuario) {
        List<Emprestimo> emprestimos = usuario.listEmprestimos();
        for (Emprestimo emprestimo : emprestimos) {
            if (!emprestimo.isDevolvido()) {
                System.out.println("Data Empréstimo: " + dateFormat.format(emprestimo.getDataEmprestimo()));
                System.out.println("Livros:");
                for (Livro livro : emprestimo.listLivros()) {
                    System.out.println("  - Código: " + livro.getCodigo() + ", Título: " + livro.getTitulo());
                }
                System.out.println();
            }
        }
    }

    public static void darBaixaEmprestimo(Usuario usuario, String codigoLivro) {
        Livro livro = usuario.pesquisaLivro(codigoLivro);
        if (livro != null) {
            Emprestimo emprestimo = livro.getEmprestimo();
            if (emprestimo != null && !emprestimo.isDevolvido()) {
                Date dataDevolucao = new Date();
                emprestimo.devolveLivros(dataDevolucao);
                System.out.println("Devolução efetuada com sucesso!");
            } else {
                System.out.println("Livro não emprestado ou já devolvido.");
            }
        } else {
            System.out.println("Livro não encontrado.");
        }
    }
    */
}

