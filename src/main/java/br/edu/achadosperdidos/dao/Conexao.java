package br.edu.achadosperdidos.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Conexao {

    public static Connection conectar() throws SQLException {
        Properties propriedades = new Properties();

        try (FileInputStream arquivo = new FileInputStream("config.properties")) {
            propriedades.load(arquivo);
        } catch (IOException e) {
            throw new SQLException("Não foi possível ler o config.properties.", e);
        }

        String url = propriedades.getProperty("db.url");
        String usuario = propriedades.getProperty("db.user");
        String senha = propriedades.getProperty("db.password");

        return DriverManager.getConnection(url, usuario, senha);
    }
}
