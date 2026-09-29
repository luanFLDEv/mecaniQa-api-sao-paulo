package br.com.mecaniQA.api.Repository;

import br.com.mecaniQA.api.Enums.StatusOrdemServico;
import br.com.mecaniQA.api.model.OrdemServico;
import java.util.ArrayList;
import java.util.List;


public class OrdemServicoRepository {
    private static OrdemServicoRepository instance;
    private List<OrdemServico> ordensServico;

    private OrdemServicoRepository() {
        this.ordensServico = new ArrayList<>();
    }

    public static OrdemServicoRepository getInstance() {
        if (instance == null) {
            instance = new OrdemServicoRepository();
        }
        return instance;
    }


    public OrdemServico cadastrar(OrdemServico ordemServico) {
        if (ordemServico != null) {
            ordensServico.add(ordemServico);
        }
        return ordemServico;
    }

    public List<OrdemServico> listarTodas() {
        return new ArrayList<>(ordensServico);
    }


    public OrdemServico buscarPorNumero(Long numero) {
        for (OrdemServico os : ordensServico) {
            if (os.getNumeroOS() == numero) {
                return os;
            }
        }
        return null;
    }


    public List<OrdemServico> buscarPorClienteId(Long clienteId) {
        List<OrdemServico> ordensCliente = new ArrayList<>();
        for (OrdemServico os : ordensServico) {
            if (os.getCliente() != null && os.getCliente().getIdCliente() == clienteId) {
                ordensCliente.add(os);
            }
        }
        return ordensCliente;
    }


    public List<OrdemServico> buscarPorVeiculoId(Long veiculoId) {
        List<OrdemServico> ordensVeiculo = new ArrayList<>();
        for (OrdemServico os : ordensServico) {
            if (os.getVeiculo() != null && os.getVeiculo().getIdVeiculo() == veiculoId) {
                ordensVeiculo.add(os);
            }
        }
        return ordensVeiculo;
    }


    public List<OrdemServico> buscarPorStatus(StatusOrdemServico status) {
        List<OrdemServico> ordensStatus = new ArrayList<>();
        for (OrdemServico os : ordensServico) {
            if (os.getStatus() == status) {
                ordensStatus.add(os);
            }
        }
        return ordensStatus;
    }


    public OrdemServico atualizar(Long numero, OrdemServico ordemServicoAtualizada) {
        OrdemServico osExistente = buscarPorNumero(numero);
        if (osExistente != null) {
            osExistente.setCliente(ordemServicoAtualizada.getCliente());
            osExistente.setVeiculo(ordemServicoAtualizada.getVeiculo());
            osExistente.setStatus(ordemServicoAtualizada.getStatus());
            osExistente.setDescricaoProblema(ordemServicoAtualizada.getDescricaoProblema());
            osExistente.setObservacoes(ordemServicoAtualizada.getObservacoes());
            osExistente.setValorTotal(ordemServicoAtualizada.getValorTotal());
        }
        return osExistente;
    }


    public OrdemServico atualizarStatus(Long numero, StatusOrdemServico novoStatus) {
        OrdemServico osExistente = buscarPorNumero(numero);
        if (osExistente != null) {
            osExistente.setStatus(novoStatus);
            if (novoStatus == StatusOrdemServico.EXECUTADO) {
                osExistente.finalizar();
            }
        }
        return osExistente;
    }


    public OrdemServico deletar(Long numero) {
        OrdemServico os = buscarPorNumero(numero);
        if (os != null) {
            ordensServico.remove(os);
        }
        return os;
    }


    public int getTotalOrdensServico() {
        return ordensServico.size();
    }


    public void limpar() {
        ordensServico.clear();
    }
}