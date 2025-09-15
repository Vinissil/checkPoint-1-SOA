package br.com.loja.dto;

import br.com.loja.domain.Cliente;
import br.com.loja.domain.Produto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.DecimalMin;
import java.math.BigDecimal;

public class DTOs {
    public record ClienteRequestDTO(@NotBlank String nome, @Email String email, @NotBlank String documento) {}
    public record ClienteResponseDTO(Long id, String nome, String email, String documento) {
        public static ClienteResponseDTO from(Cliente c){
            return new ClienteResponseDTO(c.getId(), c.getNome(), c.getEmail(), c.getDocumento());
        }
    }
    public record ProdutoRequestDTO(@NotBlank String nome, @DecimalMin("0.01") BigDecimal preco, String categoria, String descricao, Boolean ativo) {}
    public record ProdutoResponseDTO(Long id, String nome, BigDecimal preco, String categoria, String descricao, Boolean ativo) {
        public static ProdutoResponseDTO from(Produto p){
            return new ProdutoResponseDTO(p.getId(), p.getNome(), p.getPreco(), p.getCategoria(), p.getDescricao(), p.getAtivo());
        }
    }
}
