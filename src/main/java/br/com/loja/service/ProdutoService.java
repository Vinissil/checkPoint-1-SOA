package br.com.loja.service;

import br.com.loja.domain.Produto;
import br.com.loja.dto.DTOs.ProdutoRequestDTO;
import br.com.loja.dto.DTOs.ProdutoResponseDTO;
import br.com.loja.exception.ResourceNotFoundException;
import br.com.loja.repository.ProdutoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProdutoService {
    private final ProdutoRepository repo;
    public ProdutoService(ProdutoRepository repo){ this.repo = repo; }
    public Page<ProdutoResponseDTO> listar(String categoria, Boolean ativo, Pageable pageable){
        String cat = categoria == null ? "" : categoria;
        if (ativo == null) return repo.findByCategoriaContainingIgnoreCase(cat, pageable).map(ProdutoResponseDTO::from);
        return repo.findByCategoriaContainingIgnoreCaseAndAtivo(cat, ativo, pageable).map(ProdutoResponseDTO::from);
    }
    public ProdutoResponseDTO buscar(Long id){
        Produto p = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado"));
        return ProdutoResponseDTO.from(p);
    }
    @Transactional
    public ProdutoResponseDTO criar(ProdutoRequestDTO dto){
        Produto p = new Produto();
        p.setNome(dto.nome());
        p.setPreco(dto.preco());
        p.setCategoria(dto.categoria());
        p.setDescricao(dto.descricao());
        p.setAtivo(dto.ativo());
        return ProdutoResponseDTO.from(repo.save(p));
    }
    @Transactional
    public ProdutoResponseDTO atualizar(Long id, ProdutoRequestDTO dto){
        Produto p = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado"));
        p.setNome(dto.nome());
        p.setPreco(dto.preco());
        p.setCategoria(dto.categoria());
        p.setDescricao(dto.descricao());
        p.setAtivo(dto.ativo());
        return ProdutoResponseDTO.from(repo.save(p));
    }
    @Transactional
    public void excluir(Long id){
        Produto p = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado"));
        repo.delete(p);
    }
}
