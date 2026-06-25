package dominio;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Emprestimo {
	private Date dataEmprestimo;
    private Date dataDevolucao;
    private Usuario usuario;
    private List<Livro> livros = new ArrayList<>();

    protected Emprestimo(Date dataEmprestimo, Usuario usuario) {
        this.dataEmprestimo = dataEmprestimo;
        this.usuario = usuario;
    }

    /*protected*/ public Emprestimo(Date dataEmprestimo, Usuario usuario, List<Livro> livros) {
        this.dataEmprestimo = dataEmprestimo;
        this.usuario = usuario;
        //this.livros = livros;
        for(Livro l : livros) {
        	adicionaLivro(l);        	
        }
    }
    
    public Date getDataEmprestimo(){
        return dataEmprestimo;
    }
    
    public Date getDataDevolucao(){
        return dataDevolucao;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public List<Livro> listLivros() {
        return livros;
    }

    public /*protected*/ void setUsuario(Usuario usuario) {
    	this.usuario = usuario;
    }
    
    protected void adicionaLivro(Livro livro) {
        if (livro.isDisponivel()) {
            livros.add(livro);
            livro.setDisponivel(false);
        }
    }
    
    public /*protected*/ void devolveLivros(Date dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
        for (Livro livro : livros) {
            livro.setDisponivel(true);
        }
    }

    public /*protected*/ boolean isDevolvido() {
        return dataDevolucao != null;
    }

	@Override
	public String toString() {
		return "Emprestimo [dataEmprestimo=" + dataEmprestimo + ", dataDevolucao=" + dataDevolucao + ", usuario="
				+ usuario + ", livros=" + livros + ", isDevolvido()=" + isDevolvido() + "]";
	}
    // Esse método vai para uma das Telas...
	 public static void listarLivrosNaoDisponiveis(Usuario usuario) {
	        List<Livro> livrosNaoDisponiveis = new ArrayList<>();

	        for (Emprestimo emprestimo : usuario.listarEmprestimosPendentes()) {
	            for (Livro livro : emprestimo.listLivros()) {
	                if (!livro.getDisponivel()) {
	                    livrosNaoDisponiveis.add(livro);
	                }
	            }
	        }

	        if (livrosNaoDisponiveis.isEmpty()) {
	            System.out.println("Não há livros não disponíveis.");
	        } else {
	            System.out.println("Livros não disponíveis:");
	            for (Livro livro : livrosNaoDisponiveis) {
	                System.out.println("Código: " + livro.getCodigo() + ", Título: " + livro.getTitulo() +
	                                   ", Usuário: " + livro.getEmprestimo().getUsuario().getNome());
	            }
	        }
	    }
}

