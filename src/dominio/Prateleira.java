package dominio;

import java.util.ArrayList;
import java.util.List;

public class Prateleira {
		private int numero;
	    private Armario armario;
	    private List<Livro> livros = new ArrayList<>();

	    public Prateleira(int numero, Armario armario) {
	        this.numero = numero;
	        this.armario = armario;
	    }
	    
	    public int getNumero(){
	        return numero;
	    }

	    public Armario getArmario() {
	        return armario;
	    }
	    
	    protected void setArmario(Armario armario) {
	    	this.armario = armario;
		}

	    protected List<Livro> getLivros() {
	        return livros;
	    }

	    protected void adicionaLivro(Livro livro) {
	        livros.add(livro);
	    }

	    protected void removeLivro(Livro livro) {
	        livros.remove(livro);
	    }
	    
}
