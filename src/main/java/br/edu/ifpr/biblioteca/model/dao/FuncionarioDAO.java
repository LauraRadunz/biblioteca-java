package br.edu.ifpr.biblioteca.model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException; // Importe!
import java.util.ArrayList;
import br.edu.ifpr.biblioteca.model.Funcionario;

public class FuncionarioDAO {

    // Verifica se o funcionário com o código enviado existe
    public static boolean verificarFuncionarioExistente(int idFuncionario) throws SQLException {
        String sql = "SELECT EXISTS (SELECT 1 FROM Funcionario WHERE idFuncionario = ?)";
        try (Connection con = ConnectionFactory.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idFuncionario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) == 1;
                }
            }
        }
        return false;
    }

    // Cadastra um funcionário no banco de dados
    public static void cadastrarFuncionarioDAO(Funcionario f) throws SQLException {
        String sql = "INSERT INTO Funcionario (nome, salario) VALUES (?,?)";
        try (Connection con = ConnectionFactory.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, f.getNome());
            ps.setFloat(2, f.getSalario());
            ps.executeUpdate();
        }
    }

    // Cria um array list com os funcionários existentes - Para poder listá-los em outra função
    public static ArrayList<Funcionario> listarFuncionariosDAO() throws SQLException {
        ArrayList<Funcionario> lista = new ArrayList<>();
        String sql = "SELECT * FROM Funcionario";
        try (Connection con = ConnectionFactory.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Funcionario f = new Funcionario();
                f.setCodigo(rs.getInt("idFuncionario"));
                f.setNome(rs.getString("nome"));
                f.setSalario(rs.getFloat("salario"));
                lista.add(f);
            }
        }
        return lista;
    }

    // Retorna um funcionário depois de buscá-lo pelo código
    public static Funcionario buscarFuncionarioDAO(int codigo) throws SQLException {
        String sql = "SELECT * FROM Funcionario WHERE idFuncionario = ?";
        try (Connection con = ConnectionFactory.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Funcionario f = new Funcionario();
                    f.setCodigo(rs.getInt("idFuncionario"));
                    f.setNome(rs.getString("nome"));
                    f.setSalario(rs.getFloat("salario"));
                    return f;
                }
            }
        }
        return null; 
    }

    // Remove um funcionário do banco de dados pelo código do mesmo
    public static boolean removerFuncionarioDAO(int codigo) throws SQLException {
        String sql = "DELETE FROM Funcionario WHERE idFuncionario = ?";
        try (Connection con = ConnectionFactory.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, codigo);
            int linhasAfetadas = ps.executeUpdate();
            return linhasAfetadas > 0;
        }
    }

    // Atualiza um funcionário no banco de dados
    public static void atualizarFuncionarioDAO(Funcionario f) throws SQLException {
        String sql = "UPDATE Funcionario SET nome = ?, salario = ? WHERE idFuncionario = ?";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, f.getNome());
            ps.setFloat(2, f.getSalario());
            ps.setInt(3, f.getCodigo());
            ps.executeUpdate();
        }
    }
}