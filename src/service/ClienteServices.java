package service;

import Exceptions.Clientes.CpfIncorretoException;
import model.Cliente;
import repository.ClienteRepository;

import java.util.ArrayList;
import java.util.List;

public class ClienteServices {
    private ClienteRepository clienteRepository;

    public ClienteServices(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> listarClientes(){
        List<Cliente> clientes = new ArrayList<>(clienteRepository.Listar());
        return clientes;
    }

    public boolean adicionarCliente(Cliente cliente){
        int cpf = cliente.getCpf().length();
        System.out.println(cpf);
        if(cpf == 11){
            return clienteRepository.inserir(cliente);
        }else {
            throw  new CpfIncorretoException("Numero de digitos do CPF estão incorretos ");
        }


    }

    public boolean atualizarCliente(int id,Cliente cliente){
        int cpf = cliente.getCpf().length();
        if(cpf == 11){
            return clienteRepository.atualizar(id,cliente);
        }else {
            throw  new CpfIncorretoException("Numero de digitos do CPF estão incorretos ");
        }
    }

    public boolean deletarCliente(String cpf){
        return clienteRepository.deletar(cpf);
    }
}
