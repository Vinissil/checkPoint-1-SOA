package br.com.loja.repository;

import br.com.loja.domain.Cliente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    Optional<Cliente> findByEmail(String email);
    Page<Cliente> findByNomeContainingIgnoreCaseAndEmailContainingIgnoreCase(String nome, String email, Pageable pageable);
}
