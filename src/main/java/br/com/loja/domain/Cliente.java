package br.com.loja.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name="cliente", uniqueConstraints = @UniqueConstraint(columnNames = "email"))
public class Cliente {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    private String nome;
    @Email @Column(nullable = false, unique = true)
    private String email;
    @NotBlank
    private String documento;

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public String getNome() {return nome;}
    public void setNome(String nome) {this.nome = nome;}
    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}
    public String getDocumento() {return documento;}
    public void setDocumento(String documento) {this.documento = documento;}
}
