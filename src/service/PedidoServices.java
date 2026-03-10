package service;

import Exceptions.Clientes.ClienteNaoEncontradoException;
import Exceptions.Produtos.ProdutoNaoEncontradoException;
import Exceptions.pedido.EstoqueInsuficienteException;
import connection.ConexaoDB;
import model.Cliente;
import model.Produto;
import repository.PedidoRepository;

import java.sql.Connection;

public class PedidoServices {
    private PedidoRepository repository;

    public PedidoServices(PedidoRepository repository) {
        this.repository = repository;
    }

    public void realizarPedido(String cpf, String nomeProduto, int quantidade) {

        try (Connection conn = ConexaoDB.connection()) {

            conn.setAutoCommit(false);

            int clienteId = repository.buscarIdCliente(conn, cpf);

            if (clienteId == 0) {
                throw new ClienteNaoEncontradoException("Cliente não encontrado");
            }

            int produtoId = repository.buscarIdProduto(conn, nomeProduto);

            if (produtoId == 0) {
                throw new ProdutoNaoEncontradoException("Produto não encontrado");
            }

            int estoque = repository.buscarEstoque(conn, produtoId);

            if (estoque < quantidade) {
                throw new EstoqueInsuficienteException("Estoque insuficiente");
            }

            double preco = repository.buscarPrecoProduto(conn, produtoId);

            int pedidoId = repository.criarPedido(conn, clienteId);

            repository.criarItemPedido(
                    conn,
                    pedidoId,
                    produtoId,
                    quantidade,
                    preco
            );

            int novoEstoque = estoque - quantidade;

            repository.atualizarEstoque(conn, produtoId, novoEstoque);

            double total = calcularTotal(preco, quantidade);

            conn.commit();

            System.out.println("Pedido realizado com sucesso");
            System.out.println("Valor total: " + total);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private double calcularTotal(double preco, int quantidade) {
        return preco * quantidade;
    }

    }


