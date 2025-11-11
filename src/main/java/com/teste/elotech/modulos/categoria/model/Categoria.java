package com.teste.elotech.modulos.categoria.model;

import com.teste.elotech.modulos.categoria.dto.CategoriaRequest;
import com.teste.elotech.modulos.livro.model.Livro;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Optional;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "CATEGORIA")
public class Categoria {

    @Id
    @SequenceGenerator(name = "SEQ_CATEGORIA", sequenceName = "SEQ_CATEGORIA", allocationSize = 1)
    @GeneratedValue(generator = "SEQ_CATEGORIA", strategy = GenerationType.SEQUENCE)
    private Integer id;

    @Column(name = "NOME", length = 120, nullable = false)
    private String nome;

    @OneToMany(mappedBy = "categoria", cascade = CascadeType.ALL)
    private List<Livro> livros;

    public static Categoria of(String nome) {
        return Categoria.builder()
            .nome(nome)
            .build();
    }

    public void atualizar(CategoriaRequest request) {
        this.nome = Optional.of(request.nome()).orElse(this.nome);
    }
}
