package br.com.loja.repository;

import br.com.loja.domain.Produto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    Page<Produto> findByCategoriaContainingIgnoreCase(String categoria, Pageable pageable);
    Page<Produto> findByCategoriaContainingIgnoreCaseAndAtivo(String categoria, Boolean ativo, Pageable pageable);
}
