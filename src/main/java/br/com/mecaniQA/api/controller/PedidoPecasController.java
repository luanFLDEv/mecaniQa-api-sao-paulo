package br.com.mecaniQA.api.controller;

import br.com.mecaniQA.api.Repository.PedidoPecasRepository;
import br.com.mecaniQA.api.Repository.ItemPedidoRepository;
import br.com.mecaniQA.api.Repository.OrdemServicoRepository;
import br.com.mecaniQA.api.Repository.PecasRepository;
import br.com.mecaniQA.api.dto.PedidoPecasDTO;
import br.com.mecaniQA.api.dto.ItemPedidoDTO;
import br.com.mecaniQA.api.dto.StatusPedidoChangeDTO;
import br.com.mecaniQA.api.Enums.StatusPedidoPecas;
import br.com.mecaniQA.api.mapper.PedidoPecasMapper;
import br.com.mecaniQA.api.mapper.ItemPedidoMapper;
import br.com.mecaniQA.api.model.PedidoPecas;
import br.com.mecaniQA.api.model.ItemPedido;
import br.com.mecaniQA.api.model.OrdemServico;
import br.com.mecaniQA.api.model.Pecas;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/api/pedidoPecas")
public class PedidoPecasController {
    private PedidoPecasRepository pedidoPecasRepository = PedidoPecasRepository.getInstance();
    private ItemPedidoRepository itemPedidoRepository = ItemPedidoRepository.getInstance();
    private OrdemServicoRepository ordemServicoRepository = OrdemServicoRepository.getInstance();
    private PecasRepository pecasRepository = PecasRepository.getInstance();


    @PostMapping
    public ResponseEntity<PedidoPecasDTO> criarPedidoPecas(@RequestBody PedidoPecasDTO dto) {
        try {
            // Validar dados obrigatórios
            if (dto.getNumeroOrdemServico() == 0) {
                return ResponseEntity.badRequest().build();
            }

            if (dto.getStatus() == null) {
                dto.setStatus(StatusPedidoPecas.ORCANDO);
            }

            // Buscar ordem de serviço
            OrdemServico ordemServico = ordemServicoRepository.buscarPorNumero(dto.getNumeroOrdemServico());
            if (ordemServico == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }

            // Converter DTO para Entity usando o Mapper
            PedidoPecas pedidoPecas = PedidoPecasMapper.toEntity(dto);

            // Salvar no repositório
            PedidoPecas pedidoCriado = pedidoPecasRepository.cadastrar(pedidoPecas);

            // Adicionar o pedido à ordem de serviço
            ordemServico.adicionarPedidoPecas(pedidoCriado);

            // Converter para DTO e retornar
            PedidoPecasDTO dtoRetorno = PedidoPecasMapper.toDTO(pedidoCriado);

            return ResponseEntity.status(HttpStatus.CREATED).body(dtoRetorno);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * US04 - Adicionar peças a um pedido existente
     * POST /api/pedidoPecas/{numeroPedido}/itens
     *
     * COMO estoquista, EU QUERO adicionar novas peças e suas respectivas quantidades
     * a um pedido já aberto PARA QUE a lista de materiais reflita exatamente a necessidade do reparo.
     */
    @PostMapping("/{numeroPedido}/itens")
    public ResponseEntity<ItemPedidoDTO> adicionarPecasAoPedido(
            @PathVariable long numeroPedido,
            @RequestBody ItemPedidoDTO dto) {
        try {
            // Validar dados
            if (dto.getIdPeca() == 0 || dto.getQuantidade() <= 0 || dto.getPrecoUnitario() < 0) {
                return ResponseEntity.badRequest().build();
            }

            // Buscar pedido e peça
            PedidoPecas pedidoPecas = pedidoPecasRepository.buscarPorNumero(numeroPedido);
            Pecas peca = pecasRepository.buscarPorCodigo(dto.getIdPeca());

            if (pedidoPecas == null || peca == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }

            // Verificar se o pedido está em um status que permite adição de itens
            if (pedidoPecas.getStatus() != StatusPedidoPecas.ORCANDO &&
                    pedidoPecas.getStatus() != StatusPedidoPecas.PENDENTE_PAGAMENTO) {
                return ResponseEntity.status(HttpStatus.CONFLICT).build();
            }

            // Converter DTO para Entity usando o Mapper
            ItemPedido itemPedido = ItemPedidoMapper.toEntity(dto);

            // Salvar no repositório
            ItemPedido itemCriado = itemPedidoRepository.cadastrar(itemPedido);

            // Adicionar o item ao pedido
            pedidoPecas.adicionarItem(itemCriado);

            // Converter para DTO e retornar
            ItemPedidoDTO dtoRetorno = ItemPedidoMapper.toDTO(itemCriado);

            return ResponseEntity.status(HttpStatus.CREATED).body(dtoRetorno);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


    @PutMapping("/{numeroPedido}/status")
    public ResponseEntity<PedidoPecasDTO> atualizarStatusPedido(
            @PathVariable long numeroPedido,
            @RequestBody StatusPedidoChangeDTO statusChangeDTO) {
        try {
            // Validar input
            if (statusChangeDTO.getNovoStatus() == null) {
                return ResponseEntity.badRequest().build();
            }

            // Buscar pedido
            PedidoPecas pedidoPecas = pedidoPecasRepository.buscarPorNumero(numeroPedido);
            if (pedidoPecas == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }

            // Atualizar status
            PedidoPecas pedidoAtualizado = pedidoPecasRepository.atualizarStatus(numeroPedido, statusChangeDTO.getNovoStatus());

            if (pedidoAtualizado == null) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
            }

            // Converter para DTO e retornar
            PedidoPecasDTO dtoRetorno = PedidoPecasMapper.toDTO(pedidoAtualizado);

            return ResponseEntity.ok(dtoRetorno);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


    @GetMapping
    public ResponseEntity<List<PedidoPecasDTO>> listarPedidos() {
        try {
            List<PedidoPecas> pedidos = pedidoPecasRepository.listarTodos();
            List<PedidoPecasDTO> dtos = pedidos.stream()
                    .map(PedidoPecasMapper::toDTO)
                    .collect(Collectors.toList());

            return ResponseEntity.ok(dtos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Buscar Pedido por número
     * GET /api/pedidoPecas/{numeroPedido}
     */
    @GetMapping("/{numeroPedido}")
    public ResponseEntity<PedidoPecasDTO> buscarPedido(@PathVariable long numeroPedido) {
        try {
            PedidoPecas pedidoPecas = pedidoPecasRepository.buscarPorNumero(numeroPedido);
            if (pedidoPecas == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }

            PedidoPecasDTO dto = PedidoPecasMapper.toDTO(pedidoPecas);
            return ResponseEntity.ok(dto);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


    @DeleteMapping("/{numeroPedido}")
    public ResponseEntity<Void> deletarPedido(@PathVariable long numeroPedido) {
        try {
            PedidoPecas pedidoPecas = pedidoPecasRepository.deletar(numeroPedido);
            if (pedidoPecas == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }

            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}