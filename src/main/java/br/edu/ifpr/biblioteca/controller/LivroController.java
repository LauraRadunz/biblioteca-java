package br.edu.ifpr.biblioteca.controller;

import java.sql.SQLException;
import java.util.ArrayList;
import br.edu.ifpr.biblioteca.model.Livro;
import br.edu.ifpr.biblioteca.model.dao.LivroDAO;

public class LivroController {

    // Chama a função que cadastra um livro no banco de dados enviando as informações necessárias
    public void cadastrarLivro(Livro livro) throws SQLException, IllegalArgumentException {
        if(livro.getNome() == null  || livro.getNome().isEmpty()){
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }
        LivroDAO.inserirLivro(livro);
    }

    // Chama a função que remove um livro do banco de dados enviando o código do livro
    public static boolean removerLivro(int codigo) throws SQLException {
        return LivroDAO.removerLivroDAO(codigo);
    }

    // Chama a função que retorna o livro correspondente ao código enviado
    public static Livro buscarLivroPorCodigo(int codigo) throws SQLException {
        return LivroDAO.buscarLivroPorCodigoDAO(codigo);
    }

    // Chama a função que retorna uma lista de livros
    public static ArrayList<Livro> listarLivros() throws SQLException {
        return LivroDAO.listarLivrosDAO();
    }
    
    // Chama a função que retorna uma lista de livros que contém segmentos do texto enviado pelo usuário no título
    public static ArrayList<Livro> buscarLivrosPorTitulo(String palavra) throws SQLException {
        return LivroDAO.buscarLivrosPorTituloDAO(palavra);
    }

    // Valida e chama o DAO para atualizar
    public static void atualizarLivro(Livro livro) throws SQLException, IllegalArgumentException {
        if(livro.getNome() == null || livro.getNome().isEmpty()){
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }
        if(livro.getExemplares() < livro.getEmprestados()) {
            throw new IllegalArgumentException("O total de exemplares não pode ser menor que o número de livros já emprestados!");
        }
        LivroDAO.atualizarLivroDAO(livro);
    }
}