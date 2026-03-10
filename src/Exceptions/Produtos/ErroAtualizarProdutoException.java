package Exceptions.Produtos;

public class ErroAtualizarProdutoException extends RuntimeException {
    public ErroAtualizarProdutoException(String message) {
        super(message);
    }
}
