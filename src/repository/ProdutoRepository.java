package repository;

import connection.ConexaoDB;
import model.Produto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class  ProdutoRepository {

    public boolean produtoExiste(String nome){
        String sql =
                "SELECT nome FROM produto WHERE nome = ?";

        try(Connection conn = ConexaoDB.connection();
            PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1,nome);
            ResultSet rts = pst.executeQuery();

            if(rts.next()) {
                return false;
            }else {
                return true;
            }} catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }


    public boolean inserir(Produto produto) {

        String sql2 =
                "INSERT INTO produto (nome,preco,estoque) VALUES (?,?,?)";

        try (Connection conn = ConexaoDB.connection();
             PreparedStatement pst2 = conn.prepareStatement(sql2)) {

            pst2.setString(1, produto.getNome());
            pst2.setDouble(2, produto.getPreco());
            pst2.setInt(3, produto.getQuantidade());


            int linha = pst2.executeUpdate();

            if (linha > 0) {
                return true;
            } else {
                return false;
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean atualizarProduto(String nome, Produto produto){

        String sql =
                "UPDATE produto SET nome = ?, preco = ?,estoque = ? WHERE nome = ?";

        try (Connection conn = ConexaoDB.connection();
        PreparedStatement pst = conn.prepareStatement(sql)){

            pst.setString(1,produto.getNome());
            pst.setDouble(2,produto.getPreco());
            pst.setInt(3,produto.getQuantidade());
            pst.setString(4,nome);



            int linha = pst.executeUpdate();

            return linha > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean atualizarQuantidade(int id, int quantidadeNova){

        String sql =
                "UPDATE produto SET estoque = ? WHERE id = ?";
        try(Connection conn = ConexaoDB.connection();
            PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1,quantidadeNova);
            pst.setInt(2,id);

            int linha = pst.executeUpdate();
            if(linha > 0){
                return true;
            }
            else {
                return false;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deletar(int id){

        String sql =
                "DELETE FROM produto WHERE id = ?";

        try(Connection conn = ConexaoDB.connection();
            PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1,id);

            int linha = pst.executeUpdate();
            if(linha > 0){
                return true;
            }
            else {
                return false;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Produto> listarProduto(){

        String sql=
                "SELECT id,nome,preco,estoque FROM produto";

        List<Produto> produtos = new ArrayList<>();

        try (Connection conn = ConexaoDB.connection();
        PreparedStatement pst = conn.prepareStatement(sql)){

            ResultSet rst = pst.executeQuery();


            while (rst.next()){
            int id = rst.getInt("id");
            String nome = rst.getString("nome");
            Double preco = rst.getDouble("preco");
            int estoque = rst.getInt("estoque");


            System.out.println(nome);


            produtos.add(new Produto(id,nome,preco,estoque));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return produtos;
    }


}
