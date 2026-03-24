package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        boolean ativo = true;

        while (ativo) {
            System.out.println("*****BIBLIOTECA DA MARIA*****");
            System.out.println("Deseja ver os livros disponíveis?");
            String querVerOsLivros = scanner.nextLine();

            if (querVerOsLivros.equals("NAO")) {
                System.out.println("Ok, tenha um ótimo dia :)");
                ativo = false;
                break;
            } else if (querVerOsLivros.equals("SIM")) {
                biblioteca.listarLivrosDisponiveis();
                System.out.println("Gostaria de pegar um emprestado?");
                String querEmprestimoLivro = scanner.nextLine();

                if (querEmprestimoLivro.equals("SIM")) {
                    System.out.println("Digite o id do livro que você deseja:");
                    Long idLivroSelecionado = scanner.nextLong();
                    scanner.nextLine();

                    if (idLivroSelecionado >= 1 && idLivroSelecionado <= biblioteca.getLivros().size()) {
                        Livro livroSelecionado = biblioteca.getLivros().get((int) (idLivroSelecionado - 1));

                        System.out.println("Qual o seu nome?");
                        String nomeCliente = scanner.nextLine();

                        biblioteca.emprestar(livroSelecionado.getId(), livroSelecionado, nomeCliente);

                        System.out.println("Deseja escolher mais livros disponiveis?");
                        String resposta = scanner.nextLine();

                        if (resposta.equals("NAO")) {
                            System.out.println("Ok, tenha um ótimo dia :)");
                            ativo = false;
                        } else if (resposta.equals("SIM")) {

                        }
                    } else {
                        System.out.println("ID inválido!");
                    }
                }
            } else {
                System.out.println("Não entendi sua resposta, responda com SIM ou NAO.");
            }
        }
    }
}
