package br.com.mecaniQA.api.Repository;

import br.com.mecaniQA.api.model.Veiculo;
import java.util.ArrayList;
import java.util.List;


public class VeiculoRepository {
    private static VeiculoRepository instance;
    private List<Veiculo> veiculos;

    private VeiculoRepository() {
        this.veiculos = new ArrayList<>();
    }

    public static VeiculoRepository getInstance() {
        if (instance == null) {
            instance = new VeiculoRepository();
        }
        return instance;
    }


    public Veiculo cadastrar(Veiculo veiculo) {
        if (veiculo != null) {
            veiculos.add(veiculo);
        }
        return veiculo;
    }


    public List<Veiculo> listarTodos() {
        return new ArrayList<>(veiculos);
    }


    public Veiculo buscarPorId(Long id) {
        for (Veiculo veiculo : veiculos) {
            if (veiculo.getIdVeiculo() == id) {
                return veiculo;
            }
        }
        return null;
    }

    public Veiculo buscarPorPlaca(String placa) {
        for (Veiculo veiculo : veiculos) {
            if (veiculo.getPlaca() != null && veiculo.getPlaca().equals(placa)) {
                return veiculo;
            }
        }
        return null;
    }


    public List<Veiculo> buscarPorClienteId(Long clienteId) {
        List<Veiculo> veiculosCliente = new ArrayList<>();
        for (Veiculo veiculo : veiculos) {
            if (veiculo.getCliente() != null && veiculo.getCliente().getIdCliente() == clienteId) {
                veiculosCliente.add(veiculo);
            }
        }
        return veiculosCliente;
    }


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


    public Veiculo deletar(Long id) {
        Veiculo veiculo = buscarPorId(id);
        if (veiculo != null) {
            veiculos.remove(veiculo);
        }
        return veiculo;
    }


    public int getTotalVeiculos() {
        return veiculos.size();
    }


    public void limpar() {
        veiculos.clear();
    }
}