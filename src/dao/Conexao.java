package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    
    // Altere a senha abaixo caso o seu MySQL utilize uma senha diferente (ex: "root" ou "")
    private static final String URL = "jdbc:mysql://localhost:3306/mydevpath?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "123456"; 

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}