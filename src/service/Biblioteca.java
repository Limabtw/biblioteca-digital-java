package service;

import exception.LivroIndisponivelException;
import model.Livro;
import model.Usuario;
import model.HistoricoEmprestimo;

import java.util.*;
import java.util.stream.Collectors;

public class Biblioteca {

    private List<Livro> livros;
    private List<Usuario> usuarios;
    private List<HistoricoEmprestimo> historico;

    public Biblioteca() {
        livros = new ArrayList<>();
        usuarios = new ArrayList<>();
        historico = new ArrayList<>();
    }

    // ===========================
    // LIVROS
    // ===========================

    public void cadastrarLivro(Livro livro) {

        boolean existe = livros.stream()
                .anyMatch(l ->
                        l.getTitulo().equalsIgnoreCase(livro.getTitulo())
                                && l.getAutor().equalsIgnoreCase(livro.getAutor()));

        if (existe) {

            System.out.println("Esse livro já está cadastrado.");
            return;
        }

        livros.add(livro);

        System.out.println("Livro cadastrado com sucesso!");
    }

    public void listarLivros() {

        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }

        livros.forEach(l -> {
            System.out.println("----------------------");
            System.out.println(l);
        });
    }

    public Optional<Livro> buscarLivroPorTitulo(String titulo) {

        return livros.stream()
                .filter(l -> l.getTitulo().equalsIgnoreCase(titulo))
                .findFirst();
    }

    public void listarLivrosPorAutor(String autor) {

        List<Livro> resultado = livros.stream()
                .filter(l -> l.getAutor().equalsIgnoreCase(autor))
                .toList();

        if (resultado.isEmpty()) {
            System.out.println("Nenhum livro encontrado.");
            return;
        }

        resultado.forEach(System.out::println);
    }

    public void ordenarPorTitulo() {

        Collections.sort(livros);

        System.out.println("Livros ordenados por título.");
    }

    public void ordenarPorAno() {

        livros = livros.stream()
                .sorted(Comparator.comparing(Livro::getAnoPublicacao))
                .collect(Collectors.toList());

        System.out.println("Livros ordenados por ano.");
    }

    public void agruparPorAutor() {

        Map<String, List<Livro>> mapa = livros.stream()
                .collect(Collectors.groupingBy(Livro::getAutor));

        mapa.forEach((autor, lista) -> {

            System.out.println("\nAutor: " + autor);

            lista.forEach(l -> System.out.println(" - " + l.getTitulo()));
        });
    }

    public void listarDisponiveis() {

        livros.stream()
                .filter(l -> !l.isEmprestado())
                .forEach(System.out::println);
    }

    public void listarEmprestados() {

        livros.stream()
                .filter(Livro::isEmprestado)
                .forEach(System.out::println);
    }

    // ===========================
    // USUÁRIOS
    // ===========================

    public void cadastrarUsuario(Usuario usuario) {

        boolean existe = usuarios.stream()
                .anyMatch(u -> u.getEmail().equalsIgnoreCase(usuario.getEmail()));

        if (existe) {
            System.out.println("Já existe um usuário cadastrado com esse e-mail.");
            return;
        }

        usuarios.add(usuario);

        System.out.println("Usuário cadastrado com sucesso!");
    }

    public void listarUsuarios() {

        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }

        usuarios.forEach(System.out::println);
    }

    public Optional<Usuario> buscarUsuarioPorEmail(String email) {

        return usuarios.stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    // ===========================
    // EMPRÉSTIMOS
    // ===========================

    public void emprestarLivro(String titulo, String email)
            throws LivroIndisponivelException {

        Optional<Livro> livro = buscarLivroPorTitulo(titulo);
        Optional<Usuario> usuario = buscarUsuarioPorEmail(email);

        if (livro.isEmpty()) {

            System.out.println("Livro não encontrado.");
            return;
        }

        if (usuario.isEmpty()) {

            System.out.println("Usuário não encontrado.");
            return;
        }

        if (livro.get().isEmprestado()) {

            throw new LivroIndisponivelException(
                    "Livro já está emprestado."
            );
        }

        livro.get().setEmprestado(true);

        livro.get().setUsuarioEmprestimo(usuario.get());

        historico.add(
                new HistoricoEmprestimo(
                        livro.get().getTitulo(),
                        usuario.get().getNome(),
                        java.time.LocalDateTime.now()
                )
        );

        System.out.println("Livro emprestado para "
                + usuario.get().getNome());
    }

    public void devolverLivro(String titulo) {

        Optional<Livro> livro = buscarLivroPorTitulo(titulo);

        if (livro.isPresent()) {

            livro.get().setEmprestado(false);
            livro.get().setUsuarioEmprestimo(null);

            System.out.println("Livro devolvido.");
        } else {

            System.out.println("Livro não encontrado.");
        }

    }

    // ===========================
    // GETTERS E SETTERS
    // ===========================

    public List<Livro> getLivros() {
        return livros;
    }

    public void setLivros(List<Livro> livros) {
        this.livros = livros;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    public void listarHistorico() {

        if (historico.isEmpty()) {

            System.out.println("Nenhum empréstimo registrado.");
            return;
        }

        historico.forEach(System.out::println);
    }
}

