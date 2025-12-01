package br.edu.ifpr.biblioteca.controller;
import java.sql.SQLException; // Importe este!
import java.util.ArrayList;
import br.edu.ifpr.biblioteca.model.Cliente;
import br.edu.ifpr.biblioteca.model.dao.ClienteDAO;

public class ClienteController {

    // Chama a função que cadastra um cliente no banco de dados enviando os dados necessários
    public static void cadastrarCliente(Cliente c) throws SQLException, IllegalArgumentException {
        if (c == null || c.getNome() == null || c.getNome().isEmpty()) {
            throw new IllegalArgumentException("Cliente ou nome do cliente não pode ser nulo/vazio");
        }
        ClienteDAO.cadastrarClienteDAO(c); // Repassa a ordem e exceção, se tiver
    }   

    // Chama a função que retorna uma lista de clientes
    public static ArrayList<Cliente> listarClientes() throws SQLException {
        return ClienteDAO.listarClientesDAO();
    }

    // Chama a função que retorna o cliente com o respectivo código enviado
    public static Cliente buscarCliente(int codigo) throws SQLException {
        Cliente cliente = ClienteDAO.buscarClienteDAO(codigo);
        return cliente; // Retorna cliente ou null
    }

    // Chama a função que remove um cliente do banco de dados
    public static boolean removerCliente(int codigo) throws SQLException {
        return ClienteDAO.removerClienteDAO(codigo);
    }
    

    // Chama a função que atualiza um cliente no banco de dados
    public static void atualizarCliente(Cliente c) throws SQLException, IllegalArgumentException {
        if (c.getNome() == null || c.getNome().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }
        ClienteDAO.atualizarClienteDAO(c);
    }
}