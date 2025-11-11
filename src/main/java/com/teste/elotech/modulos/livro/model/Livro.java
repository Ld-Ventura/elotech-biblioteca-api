package com.teste.elotech.modulos.livro.model;

import com.teste.elotech.modulos.categoria.model.Categoria;
import com.teste.elotech.modulos.comum.enums.EStausLivro;
import com.teste.elotech.modulos.emprestimo.model.Emprestimo;
import com.teste.elotech.modulos.livro.dto.LivroRequest;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "LIVRO")
public class Livro {

    @Id
    @SequenceGenerator(name = "SEQ_LIVRO", sequenceName = "SEQ_LIVRO", allocationSize = 1)
    @GeneratedValue(generator = "SEQ_LIVRO", strategy = GenerationType.SEQUENCE)
    private Integer id;

    @Column(name = "TITULO", length = 120, nullable = false)
    private String titulo;

    @Column(name = "AUTOR", nullable = false, length = 120)
    private String autor;

    @Column(name = "ISBN", nullable = false, length = 13)
    private String isbn;

    @Column(name = "DATA_PUBLICACAO", nullable = false)
    private LocalDate dataPublicacao;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false)
    private EStausLivro status;

    @OneToMany(mappedBy = "livro", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Emprestimo> emprestimos;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FK_CATEGORIA",
        foreignKey = @ForeignKey(name = "FK_CATEGORA_LIVRO"))
    private Categoria categoria;

    public static Livro of(LivroRequest request, Categoria categoria, EStausLivro disponivel) {
        return Livro.builder()
            .titulo(request.titulo())
            .autor(request.autor())
            .isbn(request.isbn())
            .dataPublicacao(request.dataPublicacao())
            .status(disponivel)
            .categoria(categoria)
            .build();
    }

    public void atualizar(LivroRequest request) {
        this.titulo = Optional.of(request.titulo()).orElse(this.titulo);
        this.autor = Optional.of(request.autor()).orElse(this.autor);
        this.isbn = Optional.of(request.isbn()).orElse(this.isbn);
        this.dataPublicacao = Optional.ofNullable(request.dataPublicacao()).orElse(this.dataPublicacao);
    }
}
