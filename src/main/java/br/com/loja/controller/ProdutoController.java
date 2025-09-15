package br.com.loja.controller;

import br.com.loja.dto.DTOs.ProdutoRequestDTO;
import br.com.loja.dto.DTOs.ProdutoResponseDTO;
import br.com.loja.service.ProdutoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;

@RestController
@RequestMapping("/produtos")
@Tag(name = "Produtos")
public class ProdutoController {
    private final ProdutoService service;
    public ProdutoController(ProdutoService service){ this.service = service; }
    @GetMapping
    @Operation(summary = "Lista produtos", description = "Filtros: categoria, ativo")
    public ResponseEntity<Page<ProdutoResponseDTO>> listar(@RequestParam(required = false) String categoria,
                                                           @RequestParam(required = false) Boolean ativo,
                                                           Pageable pageable){
        return ResponseEntity.ok(service.listar(categoria, ativo, pageable));
    }
    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponseDTO> buscar(@PathVariable Long id){
        return ResponseEntity.ok(service.buscar(id));
    }
    @PostMapping
    public ResponseEntity<ProdutoResponseDTO> criar(@Valid @RequestBody ProdutoRequestDTO dto){
        ProdutoResponseDTO salvo = service.criar(dto);
        return ResponseEntity.created(URI.create("/produtos/" + salvo.id())).body(salvo);
    }
    @PutMapping("/{id}")
    public ResponseEntity<ProdutoResponseDTO> atualizar(@PathVariable Long id, @Valid @RequestBody ProdutoRequestDTO dto){
        return ResponseEntity.ok(service.atualizar(id, dto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id){
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
