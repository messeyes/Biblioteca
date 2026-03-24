package org.example;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {


    private List<Livro> livros = new ArrayList<>();
    private List<Autor> autores = new ArrayList<>();
    private List<Emprestimo> emprestimos= new ArrayList();

    public void inicializarDados() {

        Autor autor1 = new Autor(1L, "Sylvia Plath", "Americana");
        Autor autor2 = new Autor(2L, "Fiódor Dostoiévski", "Russo");

        autores.add(autor1);
        autores.add(autor2);

        Livro livro1 = new Livro(1L, "A redoma de vidro", autor1);
        Livro livro2 = new Livro(2L, "Demônios", autor2);
        Livro livro3 = new Livro(3L, "Irmãos Karamazov", autor2);

        livros.add(livro1);
        livros.add(livro2);
    }

    public Biblioteca() {
        inicializarDados();
    }

    public void listarLivrosDisponiveis() {
        for (Livro livro : livros) {
            if (livro.getDisponivel() == true) {
                System.out.println(livro.getId() + " - " + livro.getAutor() + " - " + livro.getTitulo() );
            }
        }
    }

    public void emprestar(Long id, Livro livro, String nomeCLiente) {
        if (livro.getDisponivel() == true) {
            System.out.println("Emprestimo realizado :)");
            Emprestimo emprestimo = new Emprestimo(id, livro, nomeCLiente);
            emprestimos.add(emprestimo);
            livro.setDisponivel(false);
        }
    }

    public List<Autor> getAutores() {
        return autores;
    }

    public List<Livro> getLivros() {
        return livros;
    }

    public List<Emprestimo> getEmprestimos() {
        return emprestimos;
    }
}
