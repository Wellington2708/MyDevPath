package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Cliente;

public class ClienteDAO {

    public void cadastrar(Cliente c) throws SQLException {
        String sql = "INSERT INTO usuario (nome_usuario, cpf_usuario, email_usuario) VALUES (?, ?, ?)";
        
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, c.getNomeCliente());
            stmt.setString(2, c.getCpfCliente());
            stmt.setString(3, c.getEmailCliente());
            stmt.executeUpdate();
        }
    }

    public List<Cliente> listarTodos() throws SQLException {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT id_usuario, nome_usuario, cpf_usuario, email_usuario FROM usuario";
        
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Cliente c = new Cliente(
                    rs.getInt("id_usuario"),
                    rs.getString("nome_usuario"),
                    rs.getString("cpf_usuario"),
                    rs.getString("email_usuario")
                );
                lista.add(c);
            }
        }
        return lista;
    }

    public Integer buscarIdPorNome(String nomeCliente) throws SQLException {
        String sql = "SELECT id_usuario FROM usuario WHERE nome_usuario = ?";
        
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, nomeCliente);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id_usuario");
                }
            }
        }
        return null;
    }
}