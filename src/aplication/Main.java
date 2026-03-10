package aplication;

import model.Cliente;
import model.Produto;
import repository.ClienteRepository;
import repository.PedidoRepository;
import repository.ProdutoRepository;
import service.ClienteServices;
import service.PedidoServices;
import service.ProdutoServices;

import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {

        ClienteServices clienteService =
                new ClienteServices(new ClienteRepository());

        ProdutoServices produtoService =
                new ProdutoServices(new ProdutoRepository());

        PedidoServices pedidoService =
                new PedidoServices(new PedidoRepository());


        while (true) {

            System.out.println("""
                    
                    ==== SISTEMA DE VENDAS ====
                    
                    1 - Clientes
                    2 - Produtos
                    3 - Realizar Compra
                    4 - Sair
                    """);

            int opcao = sc.nextInt();

            switch (opcao) {

                case 1 -> menuCliente(clienteService);

                case 2 -> menuProduto(produtoService);

                case 3 -> realizarCompra(pedidoService);

                case 4 -> {
                    System.out.println("Sistema encerrado");
                    return;
                }

                default -> System.out.println("Opção inválida");

            }

        }

    }


    private static void menuCliente(ClienteServices service) {

        while (true) {

            System.out.println("""
                    
                    ==== CLIENTES ====
                    
                    1 - Adicionar
                    2 - Atualizar
                    3 - Listar
                    4 - Voltar
                    """);

            int opcao = sc.nextInt();

            switch (opcao) {

                case 1 -> adicionarCliente(service);

                case 2 -> atualizarCliente(service);

                case 3 -> System.out.println(service.listarClientes());

                case 4 -> {
                    return;
                }

                default -> System.out.println("Opção inválida");
            }
        }
    }

    private static void adicionarCliente(ClienteServices service) {

        sc.nextLine();

        System.out.println("Nome:");
        String nome = sc.nextLine();

        System.out.println("CPF:");
        String cpf = sc.nextLine();

        System.out.println("Email:");
        String email = sc.nextLine();

        Cliente cliente = new Cliente(nome, cpf, email);

        boolean sucesso = service.adicionarCliente(cliente);

        if (sucesso) {
            System.out.println("Cliente cadastrado com sucesso");
        } else {
            System.out.println("Erro ao cadastrar cliente");
        }
    }

    private static void atualizarCliente(ClienteServices service) {

        System.out.println("ID do cliente:");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.println("Nome:");
        String nome = sc.nextLine();

        System.out.println("CPF:");
        String cpf = sc.nextLine();

        System.out.println("Email:");
        String email = sc.nextLine();

        Cliente cliente = new Cliente(nome, cpf, email);

        boolean sucesso = service.atualizarCliente(id, cliente);

        if (sucesso) {
            System.out.println("Cliente atualizado");
        } else {
            System.out.println("Erro ao atualizar cliente");
        }
    }


    private static void menuProduto(ProdutoServices service) {

        while (true) {

            System.out.println("""
                    
                    ==== PRODUTOS ====
                    
                    1 - Adicionar
                    2 - Atualizar
                    3 - Atualizar quantidade
                    4 - Listar
                    5 - Deletar
                    6 - Voltar
                    """);

            int opcao = sc.nextInt();

            switch (opcao) {

                case 1 -> adicionarProduto(service);

                case 2 -> atualizarProduto(service);

                case 3 -> atualizarQuantidade(service);

                case 4 -> service.listarInformacoes();

                case 5 -> deletarProduto(service);

                case 6 -> {
                    return;
                }

                default -> System.out.println("Opção inválida");
            }
        }
    }

    private static void adicionarProduto(ProdutoServices service) {

        sc.nextLine();

        System.out.println("Nome:");
        String nome = sc.nextLine();

        System.out.println("Preço:");
        double preco = sc.nextDouble();

        System.out.println("Quantidade:");
        int quantidade = sc.nextInt();

        Produto produto = new Produto(nome, preco, quantidade);

        boolean sucesso = service.adicionar(produto);

        if (sucesso) {
            System.out.println("Produto cadastrado");
        } else {
            System.out.println("Produto já existe");
        }
    }

    private static void atualizarProduto(ProdutoServices service) {

        sc.nextLine();

        System.out.println("Nome do produto a atualizar:");
        String nome = sc.nextLine();

        System.out.println("Novo nome:");
        String novoNome = sc.nextLine();

        System.out.println("Preço:");
        double preco = sc.nextDouble();

        System.out.println("Quantidade:");
        int quantidade = sc.nextInt();

        Produto produto = new Produto(novoNome, preco, quantidade);

        boolean sucesso = service.atualizar(nome, produto);

        if (sucesso) {
            System.out.println("Produto atualizado");
        } else {
            System.out.println("Erro ao atualizar");
        }
    }

    private static void atualizarQuantidade(ProdutoServices service) {

        System.out.println("ID do produto:");
        int id = sc.nextInt();

        System.out.println("Nova quantidade:");
        int quantidade = sc.nextInt();

        boolean sucesso = service.atualizarQuantidade(id, quantidade);

        if (sucesso) {
            System.out.println("Quantidade atualizada");
        } else {
            System.out.println("Erro ao atualizar quantidade");
        }
    }

    private static void deletarProduto(ProdutoServices service) {

        System.out.println("ID do produto:");
        int id = sc.nextInt();

        boolean sucesso = service.deletar(id);

        if (sucesso) {
            System.out.println("Produto deletado");
        } else {
            System.out.println("Erro ao deletar produto");
        }
    }


    private static void realizarCompra(PedidoServices service) {

        sc.nextLine();

        System.out.println("CPF do cliente:");
        String cpf = sc.nextLine();

        System.out.println("Produto:");
        String produto = sc.nextLine();

        System.out.println("Quantidade:");
        int quantidade = sc.nextInt();

        service.realizarPedido(cpf, produto, quantidade);
    }

}
