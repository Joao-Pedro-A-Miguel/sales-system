package Exceptions.Produtos;

public class FalhaDeletarException extends RuntimeException {
    public FalhaDeletarException(String message) {
        super(message);
    }
}
