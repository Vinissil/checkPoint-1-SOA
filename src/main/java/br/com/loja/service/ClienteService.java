package br.com.loja.service;

import br.com.loja.domain.Cliente;
import br.com.loja.dto.DTOs.ClienteRequestDTO;
import br.com.loja.dto.DTOs.ClienteResponseDTO;
import br.com.loja.exception.ConflictException;
import br.com.loja.exception.ResourceNotFoundException;
import br.com.loja.repository.ClienteRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClienteService {
    private final ClienteRepository repo;
    public ClienteService(ClienteRepository repo){ this.repo = repo; }
    public Page<ClienteResponseDTO> listar(String nome, String email, Pageable pageable){
        String n = nome == null ? "" : nome;
        String e = email == null ? "" : email;
        return repo.findByNomeContainingIgnoreCaseAndEmailContainingIgnoreCase(n, e, pageable).map(ClienteResponseDTO::from);
    }
    public ClienteResponseDTO buscar(Long id){
        Cliente c = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado"));
        return ClienteResponseDTO.from(c);
    }
    @Transactional
    public ClienteResponseDTO criar(ClienteRequestDTO dto){
        repo.findByEmail(dto.email()).ifPresent(x -> {throw new ConflictException("email já cadastrado");});
        Cliente c = new Cliente();
        c.setNome(dto.nome());
        c.setEmail(dto.email());
        c.setDocumento(dto.documento());
        return ClienteResponseDTO.from(repo.save(c));
    }
    @Transactional
    public ClienteResponseDTO atualizar(Long id, ClienteRequestDTO dto){
        Cliente c = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado"));
        if (!c.getEmail().equalsIgnoreCase(dto.email())) {
            repo.findByEmail(dto.email()).ifPresent(x -> {throw new ConflictException("email já cadastrado");});
        }
        c.setNome(dto.nome());
        c.setEmail(dto.email());
        c.setDocumento(dto.documento());
        return ClienteResponseDTO.from(repo.save(c));
    }
    @Transactional
    public void excluir(Long id){
        Cliente c = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado"));
        repo.delete(c);
    }
}
