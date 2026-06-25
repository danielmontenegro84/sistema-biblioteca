package testes;

import dominio.*;
import dados.BD;
import telas.*;

import java.util.List;
import java.util.Date;
import java.util.ArrayList;
import java.util.Calendar;

public class TestaBiblioteca2 {
	
	public static void main(String[] args) {
		
		BD bd = new BD();
		TelaBiblioteca3 tela = new TelaBiblioteca3();
		
		bd.criaUsuarios();
		System.out.println("Usuários cadastrados: ");
		System.out.println(bd.listUsuarios);
		System.out.println("");
		
		bd.criaLivros();
		System.out.println("Livros disponíveis: ");
		System.out.println(bd.listLivros);
		System.out.println("");
		
		bd.criaEmprestimos();
		System.out.println("Emprestimos realizados: ");
		System.out.println(bd.listEmprestimos);
		System.out.println("");
		
		//Aqui teria que ver qual a melhor forma de passar o empréstimo 
				//de Biblioteca para o nome do usuário...		
				
		System.out.println("Item 5.2)");
		for(Livro l : bd.listLivros) {
			if(l.isDisponivel() == false) {
				//System.out.println("A usuária " + l.getUsuario() + "tem um ou mais títulos em atraso.");
				if(l.getCodigo() == "001") {
					l.setUsuario(bd.listUsuarios.get(1));
					System.out.println("Título em empréstimo: " + l.getTitulo() + ", código: " + l.getCodigo());
					System.out.println("Com o usuário: " + l.getUsuario());
					System.out.println("");
				}
				if(l.getCodigo() == "002") {
					l.setUsuario(bd.listUsuarios.get(1));
					System.out.println("Título em empréstimo: " + l.getTitulo() + ", código: " + l.getCodigo());
					System.out.println("Com o usuário: " + l.getUsuario());
					System.out.println("");
				}
				if(l.getCodigo() == "003") {
					l.setUsuario(bd.listUsuarios.get(2));
					System.out.println("Título em empréstimo: " + l.getTitulo() + ", código: " + l.getCodigo());
					System.out.println("Com o usuário: " + l.getUsuario());
					System.out.println("");
				}
				if(l.getCodigo() == "004") {
					l.setUsuario(bd.listUsuarios.get(3));
					System.out.println("Título em empréstimo: " + l.getTitulo() + ", código: " + l.getCodigo());
					System.out.println("Com o usuário: " + l.getUsuario());
					System.out.println("");
				}
				if(l.getCodigo() == "005") {
					l.setUsuario(bd.listUsuarios.get(3));
					System.out.println("Título em empréstimo: " + l.getTitulo() + ", código: " + l.getCodigo());
					System.out.println("Com o usuário: " + l.getUsuario());
					System.out.println("");
				}
				/*else if(l.getCodigo() == "003") {
					l.setUsuario(bd.listUsuarios.get(2));
					System.out.println("Título em atraso: " + l.getTitulo() + ", código: " + l.getCodigo());
					System.out.println("Com o usuário: " + l.getUsuario());
					System.out.println("");
				}*/
			}
		}
		
		System.out.println("Item 9.2)");
		System.out.println("PARTE 1");
		bd.livrosComUsuarios();
		
		System.out.println("");
		System.out.println("Emprestimos finalizados: ");
		bd.devolucaoEmprestimo();
		
		for(Livro l : bd.listLivros) {
			//if(l.isDisponivel() == false) {
				//System.out.println("A usuária " + l.getUsuario() + "tem um ou mais títulos em atraso.");
			if(l.getCodigo() == "001") {
				l.setUsuario(bd.listUsuarios.get(0));
				System.out.println("Título em devolução: " + l.getTitulo() + ", código: " + l.getCodigo());
				System.out.println("Com o usuário: " + l.getUsuario());
				System.out.println("");
			}
			if(l.getCodigo() == "002") {
				l.setUsuario(bd.listUsuarios.get(0));
				System.out.println("Título em devolução: " + l.getTitulo() + ", código: " + l.getCodigo());
				System.out.println("Com o usuário: " + l.getUsuario());
				System.out.println("");
			}
			/*
			if(l.getCodigo() == "003") {
				l.setUsuario(bd.listUsuarios.get(2));
				System.out.println("Título em empréstimo: " + l.getTitulo() + ", código: " + l.getCodigo());
				System.out.println("Com o usuário: " + l.getUsuario());
				System.out.println("");
			}
			*/
			if(l.getCodigo() == "004") {
				l.setUsuario(bd.listUsuarios.get(0));
				System.out.println("Título em devolução: " + l.getTitulo() + ", código: " + l.getCodigo());
				System.out.println("Com o usuário: " + l.getUsuario());
				System.out.println("");
			}
			if(l.getCodigo() == "005") {
				l.setUsuario(bd.listUsuarios.get(0));
				System.out.println("Título em devolução: " + l.getTitulo() + ", código: " + l.getCodigo());
				System.out.println("Com o usuário: " + l.getUsuario());
				System.out.println("");
			}
				/*else if(l.getCodigo() == "003") {
					l.setUsuario(bd.listUsuarios.get(2));
					System.out.println("Título em atraso: " + l.getTitulo() + ", código: " + l.getCodigo());
					System.out.println("Com o usuário: " + l.getUsuario());
					System.out.println("");
				}*/
		}
				
		// TESTE PARA SABER SE O USUÁRIO DOS LIVROS DEVOLVIDOS VOLTOU 
		// A SER A BIBLIOTECA (CERTO) OU É UMA PESSOA (ERRADO)
		// O IDEAL SERIA TER UM MÉTODO PARA ISSO...
		Livro livro = bd.listLivros.get(1);
		System.out.println("Usuario do livro " + livro.getTitulo() + " é: " + livro.getUsuario());
				
		System.out.println("");
		System.out.println("Item 5.2)");
		System.out.println("ATENÇÃO: Livros ainda não disponíveis: 'disponivel=false'");
		bd.livrosComUsuarios();
		
		System.out.println("");
		System.out.println("Entre com o nome de usuário/a para dar baixa no/s livro/s");
		// Por enquanto só Maria
		// Acredito que pelo enunciado, estava sendo pedido para trabalhar com dados
		// de entrada do usuário (o nome do usuário que vai dar baixa nos livros). Mas
		// isso ainda não consegui implementar.
		Usuario u = bd.listUsuarios.get(2);
		bd.baixaLivros(u);
				
	}
	
}
		

