package dominio;

import java.util.ArrayList;
import java.util.List;

public class Armario {
    private int numero;
    private String nome;
    private List<Prateleira> prateleiras = new ArrayList<>();

    public Armario(int numero, String nome) {
        this.numero = numero;
        this.nome = nome;
        for (int i = 1; i <= 5; i++) {
            prateleiras.add(new Prateleira(numero + i, this));
        }
    }

    public List<Prateleira> listPrateleira() {
        return prateleiras;
    }

    public Prateleira pesqLivro(Livro livro) {
        for (Prateleira prateleira : prateleiras) {
            if (prateleira.getLivros().contains(livro)) {
                return prateleira;
            }
        }
        return null;
    }

    public int getNumero(){
        return numero;
    }
}

