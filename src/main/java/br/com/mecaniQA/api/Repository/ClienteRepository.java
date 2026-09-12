package br.com.mecaniQA.api.Repository;

import br.com.mecaniQA.api.model.Cliente;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository para persistência de Clientes em memória.
 * Implementa o padrão Singleton para garantir uma única instância.
 */
public class ClienteRepository {
    private static ClienteRepository instance;
    private List<Cliente> clientes;

    private ClienteRepository() {
        this.clientes = new ArrayList<>();
    }

    /**
     * Obtém a instância única do repository
     */
    public static ClienteRepository getInstance() {
        if (instance == null) {
            instance = new ClienteRepository();
        }
        return instance;
    }

    /**
     * Cadastra um novo cliente
     */
    public Cliente cadastrar(Cliente cliente) {
        if (cliente != null) {
            clientes.add(cliente);
        }
        return cliente;
    }

    /**
     * Lista todos os clientes
     */
    public List<Cliente> listarTodos() {
        return new ArrayList<>(clientes);
    }

    /**
     * Busca um cliente pelo ID
     */
    public Cliente buscarPorId(Long id) {
        for (Cliente cliente : clientes) {
            if (cliente.getIdCliente() == id) {
                return cliente;
            }
        }
        return null;
    }

    /**
     * Busca um cliente pelo CPF/CNPJ
     */
    public Cliente buscarPorCpfCnpj(String cpfCnpj) {
        for (Cliente cliente : clientes) {
            if (cliente.getCpfCnpj() != null && cliente.getCpfCnpj().equals(cpfCnpj)) {
                return cliente;
            }
        }
        return null;
    }

    /**
     * Atualiza os dados de um cliente
     */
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

    /**
     * Deleta um cliente pelo ID
     */
    public Cliente deletar(Long id) {
        Cliente cliente = buscarPorId(id);
        if (cliente != null) {
            clientes.remove(cliente);
        }
        return cliente;
    }

    /**
     * Retorna a quantidade de clientes
     */
    public int getTotalClientes() {
        return clientes.size();
    }

    /**
     * Limpa todos os clientes (útil para testes)
     */
    public void limpar() {
        clientes.clear();
    }
}