package telas;

import java.text.SimpleDateFormat;
import java.util.List;

import dominio.Emprestimo;
import dominio.Livro;
import dominio.Usuario;

public class TelaBiblioteca2 {
	private static final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

    public static void gerarRelatorioEmprestimosAtivos(Usuario usuario) {
        List<Emprestimo> emprestimosAtivos = usuario.gerarRelatorioEmprestimosAtivos();
        for (Emprestimo emprestimo : emprestimosAtivos) {
            System.out.println("Data Empréstimo: " + dateFormat.format(emprestimo.getDataEmprestimo()));
            System.out.println("Nome do Usuário: " + emprestimo.getUsuario().getNome());
            System.out.println("Livros:");
            for (Livro livro : emprestimo.listLivros()) {
                System.out.println("  - Código: " + livro.getCodigo() + ", Título: " + livro.getTitulo());
            }
            System.out.println();
        }
    }
    
    
}
