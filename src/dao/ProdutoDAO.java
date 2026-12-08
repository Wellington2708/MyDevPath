package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Fornecedor;
import model.Produto;

public class ProdutoDAO {

    public void cadastrar(Produto p) throws SQLException {
        String sql = "INSERT INTO produto (nome_produto, categoria_produto, autor_produto, fornecedor_id_fornecedor) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, p.getNomeProduto());
            stmt.setString(2, p.getCategoriaProduto());
            stmt.setString(3, p.getAutorProduto());
            stmt.setInt(4, p.getFornecedor().getIdFornecedor());
            stmt.executeUpdate();
        }
    }

    public List<Produto> listarTodos() throws SQLException {
        List<Produto> lista = new ArrayList<>();
        String sql = "SELECT p.id_produto, p.nome_produto, p.categoria_produto, p.autor_produto, "
                   + "f.id_fornecedor, f.nome_fornecedor "
                   + "FROM produto p "
                   + "INNER JOIN fornecedor f ON p.fornecedor_id_fornecedor = f.id_fornecedor";
        
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Fornecedor f = new Fornecedor();
                f.setIdFornecedor(rs.getInt("id_fornecedor"));
                f.setNomeFornecedor(rs.getString("nome_fornecedor"));

                Produto p = new Produto(
                    rs.getInt("id_produto"),
                    rs.getString("nome_produto"),
                    rs.getString("categoria_produto"),
                    rs.getString("autor_produto"),
                    f
                );
                lista.add(p);
            }
        }
        return lista;
    }
}