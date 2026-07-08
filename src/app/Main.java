package app;

import exception.LivroIndisponivelException;
import model.Livro;
import model.Usuario;
import service.Biblioteca;
import util.ArquivoUtil;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        // Carrega os dados salvos
        biblioteca.setLivros(ArquivoUtil.carregarLivros());
        biblioteca.setUsuarios(ArquivoUtil.carregarUsuarios());

        int opcao;

        do {

            System.out.println("\n===== BIBLIOTECA DIGITAL =====");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Listar livros");
            System.out.println("3 - Buscar livro por título");
            System.out.println("4 - Ordenar livros por título");
            System.out.println("5 - Ordenar livros por ano");
            System.out.println("6 - Listar livros por autor");
            System.out.println("7 - Agrupar livros por autor");
            System.out.println("8 - Cadastrar usuário");
            System.out.println("9 - Listar usuários");
            System.out.println("10 - Emprestar livro");
            System.out.println("11 - Devolver livro");
            System.out.println("12 - Listar livros disponíveis");
            System.out.println("13 - Listar livros emprestados");
            System.out.println("13 - Historico de mprestimos");
            System.out.println("0 - Sair");

            System.out.print("\nEscolha uma opção: ");
            opcao = Integer.parseInt(scanner.nextLine());

            try {

                switch (opcao) {

                    case 1:

                        System.out.print("Título: ");
                        String titulo = scanner.nextLine();

                        System.out.print("Autor: ");
                        String autor = scanner.nextLine();

                        System.out.print("Ano: ");
                        int ano = Integer.parseInt(scanner.nextLine());

                        biblioteca.cadastrarLivro(
                                new Livro(titulo, autor, ano));

                        ArquivoUtil.salvarLivros(
                                biblioteca.getLivros());

                        break;

                    case 2:

                        biblioteca.listarLivros();
                        break;

                    case 3:

                        System.out.print("Título: ");
                        titulo = scanner.nextLine();

                        biblioteca.buscarLivroPorTitulo(titulo)
                                .ifPresentOrElse(
                                        System.out::println,
                                        () -> System.out.println("Livro não encontrado.")
                                );

                        break;

                    case 4:

                        biblioteca.ordenarPorTitulo();
                        biblioteca.listarLivros();

                        break;

                    case 5:

                        biblioteca.ordenarPorAno();
                        biblioteca.listarLivros();

                        break;

                    case 6:

                        System.out.print("Autor: ");
                        autor = scanner.nextLine();

                        biblioteca.listarLivrosPorAutor(autor);

                        break;

                    case 7:

                        biblioteca.agruparPorAutor();

                        break;

                    case 8:

                        System.out.print("Nome: ");
                        String nome = scanner.nextLine();

                        System.out.print("Email: ");
                        String email = scanner.nextLine();

                        biblioteca.cadastrarUsuario(
                                new Usuario(nome, email));

                        ArquivoUtil.salvarUsuarios(
                                biblioteca.getUsuarios());

                        break;

                    case 9:

                        biblioteca.listarUsuarios();

                        break;

                    case 10:

                        System.out.print("Título do livro: ");
                        titulo = scanner.nextLine();

                        System.out.print("Email do usuário: ");
                        email = scanner.nextLine();

                        biblioteca.emprestarLivro(titulo, email);

                        ArquivoUtil.salvarLivros(
                                biblioteca.getLivros());

                        break;

                    case 11:

                        System.out.print("Título do livro: ");
                        titulo = scanner.nextLine();

                        biblioteca.devolverLivro(titulo);

                        ArquivoUtil.salvarLivros(
                                biblioteca.getLivros());

                        break;

                    case 12:

                        biblioteca.listarDisponiveis();

                        break;

                    case 13:

                        biblioteca.listarEmprestados();

                        break;

                    case 14:

                        biblioteca.listarHistorico();

                        break;

                    case 0:

                        System.out.println("Encerrando sistema...");
                        break;

                    default:

                        System.out.println("Opção inválida.");

                }

            } catch (LivroIndisponivelException e) {

                System.out.println(e.getMessage());

            } catch (NumberFormatException e) {

                System.out.println("Digite um número válido.");

            } finally {

                ArquivoUtil.salvarLivros(
                        biblioteca.getLivros());

                ArquivoUtil.salvarUsuarios(
                        biblioteca.getUsuarios());

            }

        } while (opcao != 0);

        scanner.close();

    }

}