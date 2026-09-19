package br.com.mecaniQA.api.controller;

import br.com.mecaniQA.api.Repository.OrdemServicoRepository;
import br.com.mecaniQA.api.Repository.ClienteRepository;
import br.com.mecaniQA.api.Repository.VeiculoRepository;
import br.com.mecaniQA.api.dto.OrdemServicoDTO;
import br.com.mecaniQA.api.dto.StatusChangeDTO;
import br.com.mecaniQA.api.Enums.StatusOrdemServico;
import br.com.mecaniQA.api.mapper.OrdemServicoMapper;
import br.com.mecaniQA.api.model.OrdemServico;
import br.com.mecaniQA.api.model.Cliente;
import br.com.mecaniQA.api.model.Veiculo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/api/ordensServico")
public class OrdemServicoController {
    private OrdemServicoRepository ordemServicoRepository = OrdemServicoRepository.getInstance();
    private ClienteRepository clienteRepository = ClienteRepository.getInstance();
    private VeiculoRepository veiculoRepository = VeiculoRepository.getInstance();

    @PostMapping
    public ResponseEntity<OrdemServicoDTO> criarOrdenServico(@RequestBody OrdemServicoDTO dto) {
        try {
            // Validar dados obrigatórios
            if (dto.getIdCliente() == 0 || dto.getIdVeiculo() == 0) {
                return ResponseEntity.badRequest().build();
            }

            if (dto.getDescricaoProblema() == null || dto.getDescricaoProblema().trim().isEmpty()) {
                return ResponseEntity.badRequest().build();
            }

            if (dto.getStatus() == null) {
                dto.setStatus(StatusOrdemServico.ABERTO);
            }

            // Buscar cliente e veículo
            Cliente cliente = clienteRepository.buscarPorId(dto.getIdCliente());
            Veiculo veiculo = veiculoRepository.buscarPorId(dto.getIdVeiculo());

            if (cliente == null || veiculo == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }

            // Converter DTO para Entity usando o Mapper
            OrdemServico ordemServico = OrdemServicoMapper.toEntity(dto);

            // Salvar no repositório
            OrdemServico ordemCriada = ordemServicoRepository.cadastrar(ordemServico);

            // Adicionar a OS ao cliente e veículo
            cliente.adicionarOrdenServico(ordemCriada);
            veiculo.adicionarOrdenServico(ordemCriada);

            // Converter para DTO e retornar
            OrdemServicoDTO dtoRetorno = OrdemServicoMapper.toDTO(ordemCriada);

            return ResponseEntity.status(HttpStatus.CREATED).body(dtoRetorno);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


    @PutMapping("/{numeroOS}/status")
    public ResponseEntity<OrdemServicoDTO> atualizarStatusOrdenServico(
            @PathVariable long numeroOS,
            @RequestBody StatusChangeDTO statusChangeDTO) {
        try {
            // Validar input
            if (statusChangeDTO.getNovoStatus() == null) {
                return ResponseEntity.badRequest().build();
            }

            // Buscar ordem de serviço
            OrdemServico ordemServico = ordemServicoRepository.buscarPorNumero(numeroOS);
            if (ordemServico == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }

            // Atualizar status
            OrdemServico ordemAtualizada = ordemServicoRepository.atualizarStatus(numeroOS, statusChangeDTO.getNovoStatus());

            if (ordemAtualizada == null) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
            }

            // Converter para DTO e retornar
            OrdemServicoDTO dtoRetorno = OrdemServicoMapper.toDTO(ordemAtualizada);

            return ResponseEntity.ok(dtoRetorno);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


    @GetMapping
    public ResponseEntity<List<OrdemServicoDTO>> listarOrdensServico() {
        try {
            List<OrdemServico> ordens = ordemServicoRepository.listarTodas();
            List<OrdemServicoDTO> dtos = ordens.stream()
                    .map(OrdemServicoMapper::toDTO)
                    .collect(Collectors.toList());

            return ResponseEntity.ok(dtos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


    @GetMapping("/{numeroOS}")
    public ResponseEntity<OrdemServicoDTO> buscarOrdenServico(@PathVariable long numeroOS) {
        try {
            OrdemServico ordemServico = ordemServicoRepository.buscarPorNumero(numeroOS);
            if (ordemServico == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }

            OrdemServicoDTO dto = OrdemServicoMapper.toDTO(ordemServico);
            return ResponseEntity.ok(dto);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Listar Ordens de Serviço por status
     * GET /api/ordensServico/status/{status}
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<OrdemServicoDTO>> listarPorStatus(@PathVariable StatusOrdemServico status) {
        try {
            List<OrdemServico> ordens = ordemServicoRepository.listarPorStatus(status);
            List<OrdemServicoDTO> dtos = ordens.stream()
                    .map(OrdemServicoMapper::toDTO)
                    .collect(Collectors.toList());

            return ResponseEntity.ok(dtos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


    @DeleteMapping("/{numeroOS}")
    public ResponseEntity<Void> deletarOrdenServico(@PathVariable long numeroOS) {
        try {
            OrdemServico ordemServico = ordemServicoRepository.deletar(numeroOS);
            if (ordemServico == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }

            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}