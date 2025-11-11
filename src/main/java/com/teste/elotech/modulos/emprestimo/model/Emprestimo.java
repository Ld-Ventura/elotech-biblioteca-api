package com.teste.elotech.modulos.emprestimo.model;

import com.teste.elotech.modulos.comum.enums.EStatusEmprestimo;
import com.teste.elotech.modulos.comum.enums.EStausLivro;
import com.teste.elotech.modulos.livro.model.Livro;
import com.teste.elotech.modulos.usuario.model.Usuario;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "EMPRESTIMO")
public class Emprestimo {

    @Id
    @SequenceGenerator(name = "SEQ_EMPRESTIMO", sequenceName = "SEQ_EMPRESTIMO", allocationSize = 1)
    @GeneratedValue(generator = "SEQ_EMPRESTIMO", strategy = GenerationType.SEQUENCE)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FK_USUARIO",
        foreignKey = @ForeignKey(name = "FK_USUARIO_EMPRESTIMO"), updatable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FK_LIVRO",
        foreignKey = @ForeignKey(name = "FK_LIVRO_EMPRESTIMO"), updatable = false)
    private Livro livro;

    @Column(name = "DATA_EMPRESTIMO", updatable = false, nullable = false)
    private LocalDate dataEmprestimo;

    @Column(name = "DATA_DEVOLUCAO", nullable = false)
    private LocalDate dataDevolucao;

    @Column(name = "STATUS", nullable = false)
    @Enumerated(EnumType.STRING)
    private EStatusEmprestimo status;

    public static Emprestimo of(Usuario usuario, Livro livro) {
        return Emprestimo.builder()
            .usuario(usuario)
            .livro(livro)
            .dataEmprestimo(LocalDate.now())
            .dataDevolucao(LocalDate.now().plusDays(30))
            .status(EStatusEmprestimo.ABERTO)
            .build();
    }

    public void atualizarParaConcuido() {
        this.status = EStatusEmprestimo.ENTREGUE;
        this.dataDevolucao = LocalDate.now();
        this.livro.setStatus(EStausLivro.DISPONIVEL);
    }
}
