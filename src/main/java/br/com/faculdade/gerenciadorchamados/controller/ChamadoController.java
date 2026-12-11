
package br.com.faculdade.gerenciadorchamados.controller;

import br.com.faculdade.gerenciadorchamados.dto.ChamadoRequestDTO;
import br.com.faculdade.gerenciadorchamados.dto.ChamadoResponseDTO;

import br.com.faculdade.gerenciadorchamados.model.Chamado;
import br.com.faculdade.gerenciadorchamados.model.Prioridade;
import br.com.faculdade.gerenciadorchamados.model.StatusChamado;

import br.com.faculdade.gerenciadorchamados.repository.ChamadoRepository;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {

    private final ChamadoRepository repository;

    public ChamadoController(ChamadoRepository repository) {
        this.repository = repository;
    }

    // Converte uma entidade Chamado em ChamadoResponseDTO
    private ChamadoResponseDTO converterParaResponse(Chamado chamado) {

        return new ChamadoResponseDTO(
                chamado.getId(),
                chamado.getTitulo(),
                chamado.getSolicitante(),
                chamado.getSetor(),
                chamado.getPrioridade(),
                chamado.getStatus()
        );
    }

    // Converte ChamadoRequestDTO em entidade Chamado
    private Chamado converterParaEntidade(ChamadoRequestDTO dto) {

        Chamado chamado = new Chamado();

        chamado.setTitulo(dto.getTitulo());
        chamado.setSolicitante(dto.getSolicitante());
        chamado.setSetor(dto.getSetor());
        chamado.setPrioridade(dto.getPrioridade());
        chamado.setStatus(dto.getStatus());

        return chamado;
    }

    // 4.1 - Listar todos os chamados
    @GetMapping
    public List<ChamadoResponseDTO> listarTodos() {

        return repository.findAll()
                .stream()
                .map(this::converterParaResponse)
                .collect(Collectors.toList());
    }

    // 4.2 - Buscar chamado por ID
    @GetMapping("/{id}")
    public ResponseEntity<ChamadoResponseDTO> buscarPorId(
            @PathVariable Long id) {

        Optional<Chamado> chamado = repository.findById(id);

        if (chamado.isPresent()) {

            return ResponseEntity.ok(
                    converterParaResponse(chamado.get())
            );
        }

        return ResponseEntity.notFound().build();
    }

    // 4.3 - Filtrar chamados por setor
    @GetMapping("/setor")
    public List<ChamadoResponseDTO> buscarPorSetor(
            @RequestParam String nome) {

        return repository.findBySetorIgnoreCase(nome)
                .stream()
                .map(this::converterParaResponse)
                .collect(Collectors.toList());
    }

    // 4.4 - Filtrar chamados por prioridade
    @GetMapping("/prioridade")
    public List<ChamadoResponseDTO> buscarPorPrioridade(
            @RequestParam String nivel) {

        Prioridade prioridade = Prioridade.valueOf(
                nivel.toUpperCase()
        );

        return repository.findByPrioridade(prioridade)
                .stream()
                .map(this::converterParaResponse)
                .collect(Collectors.toList());
    }

    // 4.5 - Buscar chamado pelo título
    @GetMapping("/busca")
    public List<ChamadoResponseDTO> buscarPorTitulo(
            @RequestParam String texto) {

        return repository.findByTituloContainingIgnoreCase(texto)
                .stream()
                .map(this::converterParaResponse)
                .collect(Collectors.toList());
    }

    // 4.6 - Listar chamados críticos
    @GetMapping("/criticos")
    public List<ChamadoResponseDTO> listarCriticos() {

        return repository.findByPrioridadeAndStatusNot(
                        Prioridade.ALTA,
                        StatusChamado.RESOLVIDO
                )
                .stream()
                .map(this::converterParaResponse)
                .collect(Collectors.toList());
    }

    // 4.7 - Resumo dos chamados
    @GetMapping("/resumo")
    public Map<String, Long> resumo() {

        Map<String, Long> resultado = new LinkedHashMap<>();

        resultado.put("abertos",
                repository.countByStatus(StatusChamado.ABERTO));

        resultado.put("emAndamento",
                repository.countByStatus(StatusChamado.EM_ANDAMENTO));

        resultado.put("resolvidos",
                repository.countByStatus(StatusChamado.RESOLVIDO));

        resultado.put("total", repository.count());

        return resultado;
    }

    // 4.8 - Cadastrar novo chamado
    @PostMapping
    public ResponseEntity<ChamadoResponseDTO> cadastrar(
            @RequestBody ChamadoRequestDTO dto) {

        Chamado chamado = converterParaEntidade(dto);

        Chamado chamadoSalvo = repository.save(chamado);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(converterParaResponse(chamadoSalvo));
    }

    // 4.9 - Atualizar chamado por ID
    @PutMapping("/{id}")
    public ResponseEntity<ChamadoResponseDTO> atualizar(
            @PathVariable Long id,
            @RequestBody ChamadoRequestDTO dto) {

        Optional<Chamado> chamadoExistente = repository.findById(id);

        if (chamadoExistente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Chamado chamado = chamadoExistente.get();

        chamado.setTitulo(dto.getTitulo());
        chamado.setSolicitante(dto.getSolicitante());
        chamado.setSetor(dto.getSetor());
        chamado.setPrioridade(dto.getPrioridade());
        chamado.setStatus(dto.getStatus());

        Chamado chamadoAtualizado = repository.save(chamado);

        return ResponseEntity.ok(
                converterParaResponse(chamadoAtualizado)
        );
    }

    // 4.10 - Excluir chamado por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(
            @PathVariable Long id) {

        Optional<Chamado> chamado = repository.findById(id);

        if (chamado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        repository.delete(chamado.get());

        return ResponseEntity.noContent().build();
    }

}
