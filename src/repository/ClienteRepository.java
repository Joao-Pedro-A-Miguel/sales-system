package repository;

import connection.ConexaoDB;
import model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ClienteRepository {

    public boolean inserir(Cliente cliente){

        String sql = "SELECT cpf, email FROM cliente WHERE cpf = ? OR email = ?";

        String sql2 = "INSERT INTO cliente (nome,cpf,email) VALUES(?,?,?)";

        try(Connection conn = ConexaoDB.connection();
            PreparedStatement ptmt = conn.prepareStatement(sql)){

        ptmt.setString(1, cliente.getCpf());
        ptmt.setString(2, cliente.getEmail());

        ResultSet rs = ptmt.executeQuery();

        if (rs.next()) {
            if (cliente.getCpf().equals(rs.getString("cpf"))) {
                return false;
            }
            if (cliente.getEmail().equals(rs.getString("email"))) {
                return false;
            }
        } else {

            try (PreparedStatement pst = conn.prepareStatement(sql2)){

                pst.setString(1,cliente.getNome());
                pst.setString(2,cliente.getCpf());
                pst.setString(3,cliente.getEmail());

                int linha = pst.executeUpdate();
                if(linha > 0){
                    return true;

                }
            }

        }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deletar(String cpf){
        String sql =
                "DELETE FROM cliente WHERE cpf = ?";
        try(Connection conn = ConexaoDB.connection();
        PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1,cpf);
            int linha  = pst.executeUpdate();

            if (linha > 0){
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
    public boolean atualizar(int id,Cliente cliente){
        String sql =
                "UPDATE cliente SET  nome = ?, cpf=?, email= ? WHERE id = ?";
        try(Connection conn = ConexaoDB.connection();
        PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1,cliente.getNome());
            pst.setString(2,cliente.getCpf());
            pst.setString(3,cliente.getEmail());
            pst.setInt(4,id);
            int linha = pst.executeUpdate();
            if(linha > 0) {
                return true;
            }else {
                return false;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Cliente> Listar(){

        String sql =
                "SELECT id,nome,cpf,email FROM cliente";

        List<Cliente> clienteList = new ArrayList<>();

        try(Connection conn = ConexaoDB.connection();
        PreparedStatement pst = conn.prepareStatement(sql)) {

            ResultSet rts = pst.executeQuery();
            while (rts.next()){
                int id = rts.getInt("id");
                String nome = rts.getString("nome");
                String cpf = rts.getString("cpf");
                String email = rts.getString("email");


                clienteList.add(new Cliente(id,nome,cpf,email));
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
        return clienteList;
    }

}
