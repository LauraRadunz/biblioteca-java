package br.edu.ifpr.biblioteca.controller;
import java.sql.SQLException; 
import java.util.ArrayList;
import br.edu.ifpr.biblioteca.model.Funcionario;
import br.edu.ifpr.biblioteca.model.dao.FuncionarioDAO;

public class FuncionarioController {

    // Chama a função que cadastra um funcionário no banco de dados
    public static void cadastrarFuncionario(Funcionario f) throws SQLException, IllegalArgumentException {
        if (f.getNome() == null || f.getNome().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }
        FuncionarioDAO.cadastrarFuncionarioDAO(f); 
    }

    // Chama a função que retorna uma lista de funcionários
    public static ArrayList<Funcionario> listarFuncionarios() throws SQLException {
        return FuncionarioDAO.listarFuncionariosDAO();
    }

    // Chama a função que retorna um funcionário buscado pelo código enviado
    public static Funcionario buscarFuncionario(int codigo) throws SQLException {
        return FuncionarioDAO.buscarFuncionarioDAO(codigo); 
    }

    // Chama a função que remove um funcionário específico do banco de dados pelo código
    public static boolean removerFuncionario(int codigo) throws SQLException {
        return FuncionarioDAO.removerFuncionarioDAO(codigo);
    }

    // Chama a função que atualiza um funcionário no banco de dados
    public static void atualizarFuncionario(Funcionario f) throws SQLException {
        if (f.getNome() == null || f.getNome().isEmpty()) {
            throw new IllegalArgumentException("Nome inválido");
        }
        FuncionarioDAO.atualizarFuncionarioDAO(f);
    }
}