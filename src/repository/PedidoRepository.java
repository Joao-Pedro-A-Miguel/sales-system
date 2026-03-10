package repository;


import connection.ConexaoDB;
import model.Cliente;
import model.Produto;


import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class PedidoRepository {

    public int buscarIdCliente(Connection conn, String cpf) throws SQLException {

        String sql = "SELECT id FROM cliente WHERE cpf = ?";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, cpf);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return rs.getInt("id");
            }

            return 0;
        }
    }

    public int buscarIdProduto(Connection conn, String nome) throws SQLException {

        String sql = "SELECT id FROM produto WHERE nome = ?";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, nome);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return rs.getInt("id");
            }

            return 0;
        }
    }

    public double buscarPrecoProduto(Connection conn, int idProduto) throws SQLException {

        String sql = "SELECT preco FROM produto WHERE id = ?";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, idProduto);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return rs.getDouble("preco");
            }

            return 0;
        }
    }

    public int buscarEstoque(Connection conn, int idProduto) throws SQLException {

        String sql = "SELECT estoque FROM produto WHERE id = ?";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, idProduto);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return rs.getInt("estoque");
            }

            return 0;
        }
    }

    public int criarPedido(Connection conn, int clienteId) throws SQLException {

        String sql = "INSERT INTO pedido (idCliente, dataPedido ) VALUES (?,?)";

        try (PreparedStatement pst =
                     conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pst.setInt(1, clienteId);
            pst.setDate(2, new Date(System.currentTimeMillis()));

            pst.executeUpdate();

            ResultSet rs = pst.getGeneratedKeys();

            if (rs.next()) {
                return rs.getInt(1);
            }

            return 0;
        }
    }

    public void criarItemPedido(Connection conn,
                                int pedidoId,
                                int produtoId,
                                int quantidade,
                                double preco) throws SQLException {

        String sql = """
                INSERT INTO itemPedido
                (pedidoId, produtoId, quantidade, precoUnid)
                VALUES (?,?,?,?)
                """;

        try (PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, pedidoId);
            pst.setInt(2, produtoId);
            pst.setInt(3, quantidade);
            pst.setDouble(4, preco);

            pst.executeUpdate();
        }
    }

    public void atualizarEstoque(Connection conn,
                                 int produtoId,
                                 int novoEstoque) throws SQLException {

        String sql = "UPDATE produto SET estoque = ? WHERE id = ?";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, novoEstoque);
            pst.setInt(2, produtoId);

            pst.executeUpdate();
        }
    }
}