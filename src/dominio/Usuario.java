package dominio;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Usuario {
	
    private String nome;
    private List<Emprestimo> emprestimos = new ArrayList<>();
    private static List<Usuario> usuarios = new ArrayList<>();
    private Usuario usuario;
    
    public Usuario(String nome){
        this.nome = nome;
        usuarios.add(this);
    }

    public String getNome(){
        return nome;
    }
    
    public List<Emprestimo> listEmprestimos() {
        return emprestimos;
    }    

    public int quantLivrosJahEmprestados() {
        int totalLivros = 0;
        for (Emprestimo emprestimo : emprestimos) {
            totalLivros += emprestimo.listLivros().size();
        }
        return totalLivros;
    }
    
    public int quantLivrosEmPosse2(int x) {
    	return x;
    }

    public int quantLivrosEntregues() {
        int totalLivrosEntregues = 0;
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.isDevolvido()) {
                totalLivrosEntregues += emprestimo.listLivros().size();
            }
        }
        return totalLivrosEntregues;
    }

    public Emprestimo registraEmprestimo(Date dataEmprestimo, List<Livro> livros) {
        Emprestimo emprestimo = new Emprestimo(dataEmprestimo, this, livros);
        emprestimos.add(emprestimo);
        return emprestimo;
    }

    public Emprestimo registraEmprestimo(Date dataEmprestimo) {
        Emprestimo emprestimo = new Emprestimo(dataEmprestimo, this);
        emprestimos.add(emprestimo);
        return emprestimo;
    }

    public void adicionaLivro(Livro livro, Emprestimo emprestimo) {
        emprestimo.adicionaLivro(livro);
    }

    public void devolveLivros(Date dataDevolucao, Emprestimo emprestimo) {
        emprestimo.devolveLivros(dataDevolucao);
        System.out.println("Devolução realizada.");
        System.out.println("Livros devolvidos: " + emprestimo.listLivros());
    }

    public Livro pesquisaLivro(String codigoLivro){
        for (Emprestimo emprestimo : emprestimos) {
            for (Livro livro : emprestimo.listLivros()) {
                if (livro.getCodigo().equals(codigoLivro)) {
                    return livro;
                }
            }
        }
        return null;
    }

    public List<Livro> listLivrosNaoDisponiveis() {
        List<Livro> livrosNaoDisponiveis = new ArrayList<>();
        
        for (Emprestimo emprestimo : emprestimos) {
            for (Livro livro : emprestimo.listLivros()) {
                if (!livro.getDisponivel()) {
                    livrosNaoDisponiveis.add(livro);
                }
            }
        }
        return livrosNaoDisponiveis;
    }
   
    public List<Emprestimo> gerarRelatorioEmprestimosAtivos() {
        List<Emprestimo> emprestimosAtivos = new ArrayList<>();
        for (Emprestimo emprestimo : listEmprestimos()) {
            if (emprestimo.getDataDevolucao() == null) {
                emprestimosAtivos.add(emprestimo);
            }
        }
        return emprestimosAtivos;
    }
    
    public void setNomeUsuario(String u) {
    	nome = u;
    }
    
    /* adicionado depois... */
    public static List<Usuario> getUsuarios() {
        return usuarios;
    }
    
    public List<Livro> listLivrosDisponiveis() {
        List<Livro> livrosDisponiveis = new ArrayList<>();

        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getDataDevolucao() == null) {
                livrosDisponiveis.addAll(emprestimo.listLivros());
            }
        }

        return livrosDisponiveis;
    }
    
    public List<Emprestimo> getEmprestimos() {
        return emprestimos;
    }
    
    /* para a classe TestaBiblioteca3 */
    public List<Emprestimo> listarEmprestimosPendentes() {
        List<Emprestimo> emprestimosPendentes = new ArrayList<>();

        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getDataDevolucao() == null) {
                emprestimosPendentes.add(emprestimo);
            }
        }

        return emprestimosPendentes;
    }
    
    @Override
	public String toString() {
		return "Usuario [nome=" + nome + "]";
	}

	public void setUsuario(Usuario usuario) {
    	this.usuario = usuario;
    }
}
