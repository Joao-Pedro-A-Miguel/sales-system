package service;

import Exceptions.Produtos.ErroAtualizarProdutoException;
import Exceptions.Produtos.FalhaDeletarException;
import Exceptions.Produtos.ProdutoJaExisteException;
import model.Produto;
import repository.ProdutoRepository;

import java.util.List;

public class ProdutoServices {
    private ProdutoRepository produtoRepository;

    public ProdutoServices(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public boolean adicionar(Produto produto){
        boolean nomeExiste = produtoRepository.produtoExiste(produto.getNome());
        if(nomeExiste){
            return produtoRepository.inserir(produto);
        }
        if(!nomeExiste){
            throw new ProdutoJaExisteException("Produto já existe");
        }
        return produtoRepository.inserir(produto);
    }

    public boolean atualizar(String nome, Produto produto){
        boolean produtoUp = produtoRepository.atualizarProduto(nome,produto);
        if(produtoUp){
            return true;
        }else {
            throw new ErroAtualizarProdutoException("Erro ao atualizar produto");
        }
    }

    public boolean atualizarQuantidade(int id, int quantidade){
        boolean produtoUp = produtoRepository.atualizarQuantidade(id,quantidade);
        if(produtoUp){
            return true;
        }else {
            throw new ErroAtualizarProdutoException("Erro ao atualizar quantidade de produto");
        }

    }

    public boolean deletar(int id){
        boolean produtoUp = produtoRepository.deletar(id);
        if(produtoUp){
            return true;
        }else {
            throw new FalhaDeletarException("falha ao deletar produto");
        }
    }

    public void listarInformacoes(){
        for (Produto p : produtoRepository.listarProduto()){
            System.out.println(p);
        }
    }
    public List<Produto> listarnomes(){
        return produtoRepository.listarProduto();
    }
}
