package br.com.mecaniQA.api.Repository;

import br.com.mecaniQA.api.model.Veiculo;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository para persistência de Veículos em memória.
 * Implementa o padrão Singleton para garantir uma única instância.
 */
public class VeiculoRepository {
    private static VeiculoRepository instance;
    private List<Veiculo> veiculos;

    private VeiculoRepository() {
        this.veiculos = new ArrayList<>();
    }

    /**
     * Obtém a instância única do repository
     */
    public static VeiculoRepository getInstance() {
        if (instance == null) {
            instance = new VeiculoRepository();
        }
        return instance;
    }

    /**
     * Cadastra um novo veículo
     */
    public Veiculo cadastrar(Veiculo veiculo) {
        if (veiculo != null) {
            veiculos.add(veiculo);
        }
        return veiculo;
    }

    /**
     * Lista todos os veículos
     */
    public List<Veiculo> listarTodos() {
        return new ArrayList<>(veiculos);
    }

    /**
     * Busca um veículo pelo ID
     */
    public Veiculo buscarPorId(Long id) {
        for (Veiculo veiculo : veiculos) {
            if (veiculo.getIdVeiculo() == id) {
                return veiculo;
            }
        }
        return null;
    }

    /**
     * Busca um veículo pela placa
     */
    public Veiculo buscarPorPlaca(String placa) {
        for (Veiculo veiculo : veiculos) {
            if (veiculo.getPlaca() != null && veiculo.getPlaca().equals(placa)) {
                return veiculo;
            }
        }
        return null;
    }

    /**
     * Lista todos os veículos de um cliente
     */
    public List<Veiculo> buscarPorClienteId(Long clienteId) {
        List<Veiculo> veiculosCliente = new ArrayList<>();
        for (Veiculo veiculo : veiculos) {
            if (veiculo.getCliente() != null && veiculo.getCliente().getIdCliente() == clienteId) {
                veiculosCliente.add(veiculo);
            }
        }
        return veiculosCliente;
    }

    /**
     * Atualiza os dados de um veículo
     */
    public Veiculo atualizar(Long id, Veiculo veiculoAtualizado) {
        Veiculo veiculoExistente = buscarPorId(id);
        if (veiculoExistente != null) {
            veiculoExistente.setPlaca(veiculoAtualizado.getPlaca());
            veiculoExistente.setMarcaModelo(veiculoAtualizado.getMarcaModelo());
            veiculoExistente.setAno(veiculoAtualizado.getAno());
            veiculoExistente.setCor(veiculoAtualizado.getCor());
            veiculoExistente.setNumeroMotor(veiculoAtualizado.getNumeroMotor());
            veiculoExistente.setNumeroChassi(veiculoAtualizado.getNumeroChassi());
            veiculoExistente.setQuilometragem(veiculoAtualizado.getQuilometragem());
            veiculoExistente.setObservacoes(veiculoAtualizado.getObservacoes());
        }
        return veiculoExistente;
    }

    /**
     * Deleta um veículo pelo ID
     */
    public Veiculo deletar(Long id) {
        Veiculo veiculo = buscarPorId(id);
        if (veiculo != null) {
            veiculos.remove(veiculo);
        }
        return veiculo;
    }

    /**
     * Retorna a quantidade de veículos
     */
    public int getTotalVeiculos() {
        return veiculos.size();
    }

    /**
     * Limpa todos os veículos (útil para testes)
     */
    public void limpar() {
        veiculos.clear();
    }
}