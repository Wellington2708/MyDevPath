package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Fornecedor;

public class FornecedorDAO {

    public void cadastrar(Fornecedor f) throws SQLException {
        String sql = "INSERT INTO fornecedor (nome_fornecedor, cpf_cnpj_fornecedor, email_fornecedor) VALUES (?, ?, ?)";
        
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, f.getNomeFornecedor());
            stmt.setString(2, f.getCpfCnpjFornecedor());
            stmt.setString(3, f.getEmailFornecedor());
            stmt.executeUpdate();
        }
    }

    public List<Fornecedor> listarTodos() throws SQLException {
        List<Fornecedor> lista = new ArrayList<>();
        String sql = "SELECT id_fornecedor, nome_fornecedor, cpf_cnpj_fornecedor, email_fornecedor FROM fornecedor";
        
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Fornecedor f = new Fornecedor(
                    rs.getInt("id_fornecedor"),
                    rs.getString("nome_fornecedor"),
                    rs.getString("cpf_cnpj_fornecedor"),
                    rs.getString("email_fornecedor")
                );
                lista.add(f);
            }
        }
        return lista;
    }

    // Busca o ID do fornecedor pelo nome (usado ao salvar um Produto)
    public Integer buscarIdPorNome(String nomeFornecedor) throws SQLException {
        String sql = "SELECT id_fornecedor FROM fornecedor WHERE nome_fornecedor = ?";
        
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, nomeFornecedor);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id_fornecedor");
                }
            }
        }
        return null;
    }
}