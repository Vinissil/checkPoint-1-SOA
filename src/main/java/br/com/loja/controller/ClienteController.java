package br.com.loja.controller;

import br.com.loja.dto.DTOs.ClienteRequestDTO;
import br.com.loja.dto.DTOs.ClienteResponseDTO;
import br.com.loja.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;

@RestController
@RequestMapping("/clientes")
@Tag(name = "Clientes")
public class ClienteController {
    private final ClienteService service;
    public ClienteController(ClienteService service){ this.service = service; }
    @GetMapping
    @Operation(summary = "Lista clientes", description = "Filtros: nome, email")
    public ResponseEntity<Page<ClienteResponseDTO>> listar(@RequestParam(required = false) String nome,
                                                           @RequestParam(required = false) String email,
                                                           Pageable pageable){
        return ResponseEntity.ok(service.listar(nome, email, pageable));
    }
    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> buscar(@PathVariable Long id){
        return ResponseEntity.ok(service.buscar(id));
    }
    @PostMapping
    public ResponseEntity<ClienteResponseDTO> criar(@Valid @RequestBody ClienteRequestDTO dto){
        ClienteResponseDTO salvo = service.criar(dto);
        return ResponseEntity.created(URI.create("/clientes/" + salvo.id())).body(salvo);
    }
    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> atualizar(@PathVariable Long id, @Valid @RequestBody ClienteRequestDTO dto){
        return ResponseEntity.ok(service.atualizar(id, dto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id){
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
