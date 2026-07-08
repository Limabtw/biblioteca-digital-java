package util;

import model.Livro;
import model.Usuario;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArquivoUtil {

    private static final String ARQUIVO_LIVROS = "dados/livros.dat";
    private static final String ARQUIVO_USUARIOS = "dados/usuarios.dat";

    // ==========================
    // LIVROS
    // ==========================

    public static void salvarLivros(List<Livro> livros) {

        try (ObjectOutputStream oos =
                     new ObjectOutputStream(
                             new FileOutputStream(ARQUIVO_LIVROS))) {

            oos.writeObject(livros);

            System.out.println("Livros salvos com sucesso.");

        } catch (IOException e) {

            System.out.println("Erro ao salvar livros.");
        }

    }

    @SuppressWarnings("unchecked")
    public static List<Livro> carregarLivros() {

        File arquivo = new File(ARQUIVO_LIVROS);

        if (!arquivo.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois =
                     new ObjectInputStream(
                             new FileInputStream(arquivo))) {

            return (List<Livro>) ois.readObject();

        } catch (IOException | ClassNotFoundException e) {

            System.out.println("Erro ao carregar livros.");

            return new ArrayList<>();
        }

    }

    // ==========================
    // USUÁRIOS
    // ==========================

    public static void salvarUsuarios(List<Usuario> usuarios) {

        try (ObjectOutputStream oos =
                     new ObjectOutputStream(
                             new FileOutputStream(ARQUIVO_USUARIOS))) {

            oos.writeObject(usuarios);

            System.out.println("Usuários salvos com sucesso.");

        } catch (IOException e) {

            System.out.println("Erro ao salvar usuários.");
        }

    }

    @SuppressWarnings("unchecked")
    public static List<Usuario> carregarUsuarios() {

        File arquivo = new File(ARQUIVO_USUARIOS);

        if (!arquivo.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois =
                     new ObjectInputStream(
                             new FileInputStream(arquivo))) {

            return (List<Usuario>) ois.readObject();

        } catch (IOException | ClassNotFoundException e) {

            System.out.println("Erro ao carregar usuários.");

            return new ArrayList<>();
        }

    }

}