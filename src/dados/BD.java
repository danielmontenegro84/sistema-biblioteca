package dados;

import java.util.ArrayList;

import java.util.List;
import java.util.Date;

import dominio.*;
import testes.*;

public class BD {

	public /*static*/ List<Livro> listLivros = new ArrayList<Livro>();
	public /*static*/ List<Usuario> listUsuarios = new ArrayList<Usuario>();
	public /*static*/ List<Emprestimo> listEmprestimos = new ArrayList<Emprestimo>();
	//public /*static*/ List<Emprestimo> listDevolucoes = new ArrayList<Emprestimo>();
	public /*static*/ List<Prateleira> listPrateleiras = new ArrayList<Prateleira>();
	
	Armario armario1 = new Armario(100, "Armário 100");
	Prateleira prateleira1 = new Prateleira(101, armario1);
	Prateleira prateleira2 = new Prateleira(102, armario1);
	Prateleira prateleira3 = new Prateleira(103, armario1);
	Prateleira prateleira4 = new Prateleira(104, armario1);
	
	//"Tipo" um superusuario(?)
	Usuario usuario = new Usuario("Biblioteca");
	
	public void criaUsuarios() {
	
		// Usuario (superUsuario) Biblioteca
	    Usuario biblioteca = new Usuario("Biblioteca");
	    listUsuarios.add(biblioteca);

	    // Usuario 1
	    Usuario jose = new Usuario("José");
	    listUsuarios.add(jose);

	    // Usuario 2
	    Usuario maria = new Usuario("Maria");
	    listUsuarios.add(maria);

	    // Usuario 3
	    Usuario joao = new Usuario("João");
	    listUsuarios.add(joao);

	    // Usuario 4
	    Usuario ana = new Usuario("Ana");
	    listUsuarios.add(ana);

	    // Usuario 5
	    Usuario isaias = new Usuario("Isaías");
	    listUsuarios.add(isaias);

	    // Usuario 6
	    Usuario raquel = new Usuario("Raquel");
	    listUsuarios.add(raquel);
	}

	public void criaLivros() {
		
		//Livro 0;
		Livro aprendaJava = new Livro("001", "APRENDA JAVA", true, prateleira1, usuario);
		listLivros.add(aprendaJava);
		
		Livro aprendaSQL = new Livro("002", "APRENDA SQL", true, prateleira2, usuario);
		listLivros.add(aprendaSQL);
		
		Livro comecandoProgramarEmC = new Livro("003", "COMEÇANDO A PROGRAMAR EM C", true, prateleira3, usuario);
		listLivros.add(comecandoProgramarEmC);
		
		Livro engenhariaDeSoftwareIeII = new Livro("004", "ENGENHARIA DE SOFTWARE I E II", true, prateleira4, usuario);
		listLivros.add(engenhariaDeSoftwareIeII);
		
		Livro paradigmasDeOrientacaoObjetos = new Livro("005", "PARADIGMAS DE ORIENTAÇÃO A OBJETOS", true, prateleira1, usuario);
		listLivros.add(paradigmasDeOrientacaoObjetos);
	}
	
	public void criaEmprestimos() {
				
		Emprestimo emprestimo;
		
		//1° empréstimo
		List <Livro> livrosLocados = new ArrayList <Livro>();
		livrosLocados.add(listLivros.get(0));
		livrosLocados.add(listLivros.get(1));
		Emprestimo emprestimo1 = usuario.registraEmprestimo(new Date(), livrosLocados);
		listEmprestimos.add(emprestimo1);		
		
		//2° emprestimo
		livrosLocados.clear();
		livrosLocados.add(listLivros.get(3));
		livrosLocados.add(listLivros.get(4));
		Emprestimo emprestimo2 = usuario.registraEmprestimo(new Date(), livrosLocados);
		listEmprestimos.add(emprestimo2);
		
		//3° emprestimo
		livrosLocados.clear();
		livrosLocados.add(listLivros.get(2));
		Emprestimo emprestimo3 = usuario.registraEmprestimo(new Date(), livrosLocados);
		listEmprestimos.add(emprestimo3);
	}
	
	public void devolucaoEmprestimo() {
		
		Emprestimo devolucaoEmprestimo;
		
		//1ª devolução
		List <Livro> livrosDevolvidos = new ArrayList <Livro>();
		usuario.devolveLivros(new Date(), listEmprestimos.get(0));
				
		//2ª devolução
		usuario.devolveLivros(new Date(), listEmprestimos.get(1));
	}
	
	public void livrosComUsuarios() {
		
		for (Livro l : listLivros) {
        	if(l.isDisponivel() == false) {
        		System.out.println("O livro " + l.getTitulo() + " não está disponível.");
        		System.out.println("Está em posse do usuário " + l.getUsuario());
        	}
		}
	}

	public List<Usuario> getListUsuarios() {
		return listUsuarios;
	}

	public void setListUsuarios(List<Usuario> listUsuarios) {
		this.listUsuarios = listUsuarios;
	}

	public List<Emprestimo> getListEmprestimos() {
		return listEmprestimos;
	}

	public void setListEmprestimos(List<Emprestimo> listEmprestimos) {
		this.listEmprestimos = listEmprestimos;
	}
	
	public void baixaLivros(Usuario usuario) {
		List<Emprestimo> emprestimosPendentes = new ArrayList<>();
		int i = 0;
		List<Emprestimo> le = listEmprestimos;
		for(Emprestimo e : le) {
			if(e.isDevolvido() == true) {
				// System.out.println("Situação ok.");
			}
			if(e.isDevolvido() == false) {
				emprestimosPendentes.add(e);
				if(e.getUsuario() != usuario) { // Funcionou ao usar '!=' ...mas deveria ser '=='
					System.out.println("Usuário encontrado.");
					System.out.println("Usuário com livros em atraso.");
					usuario.devolveLivros(new Date(), emprestimosPendentes.get(i));
					if(e.isDevolvido() == true) {
						System.out.println("Livro devolvido.");
					}
					i++;
				}
			}
		}
	}         
}

 