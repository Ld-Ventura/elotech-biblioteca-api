package com.teste.elotech.modulos.emprestimo.service;

import com.teste.elotech.config.dto.PageRequest;
import com.teste.elotech.modulos.categoria.model.QCategoria;
import com.teste.elotech.modulos.comum.enums.EStatusEmprestimo;
import com.teste.elotech.modulos.comum.enums.EStausLivro;
import com.teste.elotech.modulos.comum.exceptions.NotFoundException;
import com.teste.elotech.modulos.comum.exceptions.ValidacaoException;
import com.teste.elotech.modulos.emprestimo.dto.EmprestimoFiltros;
import com.teste.elotech.modulos.emprestimo.dto.EmprestimoRequest;
import com.teste.elotech.modulos.emprestimo.dto.EmprestimoResponse;
import com.teste.elotech.modulos.emprestimo.model.Emprestimo;
import com.teste.elotech.modulos.emprestimo.model.QEmprestimo;
import com.teste.elotech.modulos.emprestimo.repository.EmprestimoRepository;
import com.teste.elotech.modulos.livro.service.LivroService;
import com.teste.elotech.modulos.usuario.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor(onConstructor_ = {@Lazy})
public class EmprestimoService {

    private final EmprestimoRepository repository;
    private final UsuarioService usuarioService;
    private final LivroService livroService;

    public boolean validarSeUsuarioPossuiEmprestimosEmAberto(Integer idUsuario) {
        return repository.existsByUsuarioIdAndStatusNot(idUsuario, EStatusEmprestimo.ENTREGUE);
    }

    public boolean validarSeUsuarioPossuiEmprestimosAtrasados(Integer idUsuario) {
        return repository.existsByUsuarioIdAndStatus(idUsuario, EStatusEmprestimo.ATRASADO);
    }

    public EmprestimoResponse salvarEmprestimo(EmprestimoRequest request) {
        validarSePassivelDeEmprestimo(request.idUsuario());
        livroService.validarSeLivroEmprestado(request.idLivro());
        var usuario = usuarioService.findById(request.idUsuario());
        var livro = livroService.findById(request.idLivro());
        livro.setStatus(EStausLivro.INDISPONIVEL);
        var emprestimo = Emprestimo.of(usuario, livro);
        var emprestimoSalvo = repository.save(emprestimo);
        return EmprestimoResponse.of(emprestimoSalvo);
    }

    private void validarSePassivelDeEmprestimo(Integer idUsuario) {
        if (validarSeUsuarioPossuiEmprestimosAtrasados(idUsuario)) {
            throw new ValidacaoException("Não é possível emprestar livros para Usuários com atrasos.");
        }
    }

    public void atualizarEmprestimo(Integer id) {
        var emprestimo = findById(id);
        validarSeEmprestimoJaDevolvido(emprestimo);
        emprestimo.atualizarParaConcuido();
        repository.save(emprestimo);
    }

    public Emprestimo findById(Integer id) {
        return repository.findById(id)
            .orElseThrow(() -> new NotFoundException("Empréstimo não encontrado."));
    }

    private void validarSeEmprestimoJaDevolvido(Emprestimo emprestimo) {
        if (emprestimo.getStatus() == EStatusEmprestimo.ENTREGUE) {
            throw new ValidacaoException("Esse empréstimo ja foi concluído anteriormente.");
        }
    }

    public Page<EmprestimoResponse> listarTodos(PageRequest pageRequest, EmprestimoFiltros filtros) {
        return repository.findEmprestimosPage(pageRequest, filtros.toPredicate());
    }

    public Map<Integer, String> buscarCategoriaMaisFrequente(List<Integer> usuarioIds) {
        var categoriaMaisVistaPorUsuario = repository.findRecomendacoesByUserIds(usuarioIds).stream()
            .collect(Collectors.groupingBy(
                tupla -> tupla.get(QEmprestimo.emprestimo.usuario.id).intValue(),
                Collectors.collectingAndThen(
                    Collectors.toMap(
                        tupla -> tupla.get(QCategoria.categoria.id),
                        tupla -> tupla.get(2, Long.class),
                        Long::sum
                    ),
                    contagens -> contagens.entrySet().stream()
                        .max(Map.Entry.comparingByValue())
                        .map(Map.Entry::getKey)
                        .orElse(null)
                )
            ));
        return livroService.buscarSugestaoLivroPorCategoria(categoriaMaisVistaPorUsuario);

    }

    public void verificarEmprestimosEmAtraso() {
        var emprestimosAtrasados = repository.findAllEmprestimosAtrasandoHoje();
        emprestimosAtrasados.forEach(emprestimo -> emprestimo.setStatus(EStatusEmprestimo.ATRASADO));
        repository.saveAll(emprestimosAtrasados);
    }
}
