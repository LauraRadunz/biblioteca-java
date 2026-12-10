package br.edu.ifpr.biblioteca.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    // Os dados do banco vêm das variáveis de ambiente, assim nenhuma senha fica no código.
    // Sem as variáveis, ele tenta um MySQL local (localhost:3306, banco "biblioteca", usuário root).
    // Pra usar o banco na nuvem (TiDB Cloud), é só configurar as variáveis e DB_SSL=true.

    private static final String HOST = lerVariavel("DB_HOST", "localhost");
    private static final String PORT = lerVariavel("DB_PORT", "3306");
    private static final String DATABASE = lerVariavel("DB_NAME", "biblioteca");
    private static final String USER = lerVariavel("DB_USER", "root");
    private static final String PASSWORD = lerVariavel("DB_PASSWORD", "");
    private static final boolean SSL = Boolean.parseBoolean(lerVariavel("DB_SSL", "false"));

    // URL de conexão
    private static final String URL = "jdbc:mysql://" + HOST + ":" + PORT + "/" + DATABASE
            + (SSL ? "?useSSL=true&requireSSL=true" : "?useSSL=false&allowPublicKeyRetrieval=true");

    private static String lerVariavel(String nome, String padrao) {
        String valor = System.getenv(nome);
        return (valor == null || valor.isBlank()) ? padrao : valor;
    }

    public static Connection getConnection() {
        try {
            // A cada chamada, ele cria uma nova conexão com o banco
            System.out.println("Conectando ao banco de dados...");
            return DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (SQLException e) {
            // Lança uma exceção para quem chamou saber que deu erro
            throw new RuntimeException("Erro ao conectar ao banco de dados", e);
        }
    }
}
