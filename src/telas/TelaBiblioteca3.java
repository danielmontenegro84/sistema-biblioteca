package telas;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import dados.BD;
import java.util.Date;

import dominio.*;

public class TelaBiblioteca3 {
	
	private Usuario usuario;
	public /*private*/ BD bd;
	
	private Scanner scan = new Scanner(System.in);
	
	public TelaBiblioteca3() {
		
	}

	public void setUsuario(Usuario u){
	    if (u == null) {
	      throw new RuntimeException("Erro: usuário null.");
	    }
	    else {
	      this.usuario = u;
	    }
	}
	
	public Usuario getUsuario() {
		return usuario;
	}
	
	public void leNome() {
		System.out.print("Digite o nome do usuário: ");
		String n = scan.nextLine();
		usuario.setNomeUsuario(n);
		System.out.println("Nome digitado: " + usuario.getNome());
	}
		
}
