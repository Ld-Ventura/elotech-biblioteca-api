package com.teste.elotech.modulos.usuario.model;

import com.teste.elotech.modulos.emprestimo.model.Emprestimo;
import com.teste.elotech.modulos.usuario.dto.UsuarioRequest;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "USUARIO")
public class Usuario {

    @Id
    @SequenceGenerator(name = "SEQ_USUARIO", sequenceName = "SEQ_USUARIO", allocationSize = 1)
    @GeneratedValue(generator = "SEQ_USUARIO", strategy = GenerationType.SEQUENCE)
    private Integer id;

    @Column(name = "NOME", length = 120, nullable = false)
    private String nome;

    @Column(name = "EMAIL", nullable = false, length = 100)
    private String email;

    @Column(name = "DATA_CADASTRO", updatable = false, nullable = false)
    private LocalDateTime dataCadastro;

    @Column(name = "TELEFONE", nullable = false, length = 15)
    private String telefone;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Emprestimo> emprestimos;

    public static Usuario of(UsuarioRequest request) {
        return Usuario.builder()
            .email(request.email())
            .nome(request.nome())
            .telefone(request.telefone())
            .dataCadastro(LocalDateTime.now())
            .build();
    }

    public void atualizar(UsuarioRequest request) {
        this.nome = Optional.of(request.nome()).orElse(this.nome);
        this.email = Optional.of(request.email()).orElse(this.email);
        this.telefone = Optional.of(request.telefone()).orElse(this.telefone);
    }
}
