package br.com.mecaniQA.api.Repository;

import br.com.mecaniQA.api.model.Cliente;
import java.util.ArrayList;
import java.util.List;


public class ClienteRepository {
    private static ClienteRepository instance;
    private List<Cliente> clientes;

    private ClienteRepository() {
        this.clientes = new ArrayList<>();
    }


    public static ClienteRepository getInstance() {
        if (instance == null) {
            instance = new ClienteRepository();
        }
        return instance;
    }


    public Cliente cadastrar(Cliente cliente) {
        if (cliente != null) {
            clientes.add(cliente);
        }
        return cliente;
    }


    public List<Cliente> listarTodos() {
        return new ArrayList<>(clientes);
    }


    public Cliente buscarPorId(Long id) {
        for (Cliente cliente : clientes) {
            if (cliente.getIdCliente() == id) {
                return cliente;
            }
        }
        return null;
    }


    public Cliente buscarPorCpfCnpj(String cpfCnpj) {
        for (Cliente cliente : clientes) {
            if (cliente.getCpfCnpj() != null && cliente.getCpfCnpj().equals(cpfCnpj)) {
                return cliente;
            }
        }
        return null;
    }


    public Cliente atualizar(Long id, Cliente clienteAtualizado) {
        Cliente clienteExistente = buscarPorId(id);
        if (clienteExistente != null) {
            clienteExistente.setNome(clienteAtualizado.getNome());
            clienteExistente.setCpfCnpj(clienteAtualizado.getCpfCnpj());
            clienteExistente.setEmail(clienteAtualizado.getEmail());
            clienteExistente.setTelefone(clienteAtualizado.getTelefone());
            clienteExistente.setEndereco(clienteAtualizado.getEndereco());
            clienteExistente.setCidade(clienteAtualizado.getCidade());
            clienteExistente.setEstado(clienteAtualizado.getEstado());
            clienteExistente.setCep(clienteAtualizado.getCep());
        }
        return clienteExistente;
    }

    public Cliente deletar(Long id) {
        Cliente cliente = buscarPorId(id);
        if (cliente != null) {
            clientes.remove(cliente);
        }
        return cliente;
    }


    public int getTotalClientes() {
        return clientes.size();
    }


    public void limpar() {
        clientes.clear();
    }
}