package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Fornecedor;
import model.Pedido;
import model.Usuario;

public class PedidoDAO {

    public void cadastrar(Pedido p) throws SQLException {
        String sql = "INSERT INTO pedido (data_pedido, valor_total_pedido, usuario_id_usuario, id_funcionario_responsavel, id_fornecedor_vendedor) "
                   + "VALUES (NOW(), ?, ?, 1, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, p.getValorTotalPedido());
            stmt.setInt(2, p.getUsuario().getIdUsuario());
            stmt.setInt(3, p.getFornecedorVendedor().getIdFornecedor());
            stmt.executeUpdate();
        }
    }

    public List<Pedido> listarTodos() throws SQLException {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT id_pedido, usuario_id_usuario, id_fornecedor_vendedor, valor_total_pedido FROM pedido";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Usuario u = new Usuario();
                u.setIdUsuario(rs.getInt("usuario_id_usuario"));

                Fornecedor f = new Fornecedor();
                f.setIdFornecedor(rs.getInt("id_fornecedor_vendedor"));

                Pedido p = new Pedido();
                p.setIdPedido(rs.getInt("id_pedido"));
                p.setUsuario(u);
                p.setFornecedorVendedor(f);
                p.setValorTotalPedido(rs.getDouble("valor_total_pedido"));

                lista.add(p);
            }
        }
        return lista;
    }
}