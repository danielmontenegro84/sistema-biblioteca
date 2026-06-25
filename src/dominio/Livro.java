package dominio;

import java.util.ArrayList;
import java.util.List;

public class Livro {
	private String codigo;
    private String titulo;
    private boolean disponivel;
    private Prateleira prateleira;
    private Usuario usuario;
    private List<Prateleira> prateleiras;
 
    public Livro(String codigo, String titulo, boolean disponivel, Prateleira prateleira, Usuario usuario) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.disponivel = disponivel;
        this.prateleira = prateleira;
        this.usuario = usuario;
    }
    
    public Livro(String codigo, String titulo, boolean disponivel, List<Prateleira> prateleiras, Usuario usuario) {
    	this.codigo = codigo;
    	this.titulo = titulo;
    	this.disponivel = disponivel;
    	this.prateleiras = prateleiras;
    	this.usuario = usuario;
    }

    public Livro(String codigo, String titulo, boolean disponivel, Prateleira prateleiraNum){
        this.codigo = codigo;
        this.titulo = titulo;
        this.disponivel = disponivel;
        this.prateleira = prateleiraNum;
    }

    public Prateleira getPrateleira() {
        return prateleira;
    }

    /* Tentativa de corrigir método .addAll */

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public void setPrateleira(Prateleira prateleira) {
        this.prateleira = prateleira;
    }

    public void adicionaEmprestimo(Emprestimo emprestimo) {
        prateleira.adicionaLivro(this);
    }

    public String getCodigo(){
        return codigo;
    }

    public Usuario getUsuario(){
        return usuario;
    }

    public String getTitulo(){
        return titulo;
    }

    public boolean getDisponivel() {
        return this.disponivel;
    }
    /*
    public List<Livro> listLivros(){
    	return listLivros;
    }
    */
    public Emprestimo getEmprestimo() {
        // Itera sobre todos os empréstimos
        for (Usuario usuario : Usuario.getUsuarios()) {
            for (Emprestimo emprestimo : usuario.listEmprestimos()) {
                // Se o empréstimo contém este livro, retorna o empréstimo
                if (emprestimo.listLivros().contains(this)) {
                    return emprestimo;
                }
            }
        }
        // Se não encontrar empréstimo, retorna null
        return null;
    }

	@Override
	public String toString() {
		return "Livro [codigo=" + codigo + ", titulo=" + titulo + ", disponivel=" + disponivel + "]";
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}
        
}
