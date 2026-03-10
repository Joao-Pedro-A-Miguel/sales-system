package Exceptions.Clientes;

public class CpfIncorretoException extends RuntimeException {
    public CpfIncorretoException(String message) {
        super(message);
    }
}
