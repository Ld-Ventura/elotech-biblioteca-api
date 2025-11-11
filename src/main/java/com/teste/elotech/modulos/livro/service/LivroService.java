package com.teste.elotech.modulos.livro.service;

import com.teste.elotech.modulos.categoria.model.Categoria;
import com.teste.elotech.modulos.categoria.service.CategoriaService;
import com.teste.elotech.modulos.comum.exceptions.NotFoundException;
import com.teste.elotech.modulos.comum.exceptions.ValidacaoException;
import com.teste.elotech.modulos.livro.dto.LivroFiltros;
import com.teste.elotech.modulos.livro.dto.LivroRequest;
import com.teste.elotech.modulos.livro.dto.LivroResponse;
import com.teste.elotech.modulos.livro.model.Livro;
import com.teste.elotech.modulos.livro.repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;

import static com.teste.elotech.modulos.comum.enums.EStausLivro.DISPONIVEL;
import static com.teste.elotech.modulos.comum.enums.EStausLivro.INDISPONIVEL;

@Service
@RequiredArgsConstructor(onConstructor_ = {@Lazy})
public class LivroService {

    private final LivroRepository repository;
    private final CategoriaService categoriaService;

    public Page<LivroResponse> listarTodosLivros(Pageable pageRequest, LivroFiltros filtros) {
        return repository.findLivrosPage(pageRequest, filtros.toPredicate());
    }

    public Livro findById(Integer id) {
        return repository.findById(id)
            .orElseThrow(() -> new NotFoundException("Livro não encontrado."));
    }

    public LivroResponse salvarLivro(LivroRequest request) {
        var categoria = categoriaService.findById(request.categoriaId());
        var livro = Livro.of(request, categoria, DISPONIVEL);
        repository.save(livro);
        return LivroResponse.of(livro);
    }

    public LivroResponse getLivro(Integer id) {
        var Livro = findById(id);
        return LivroResponse.of(Livro);
    }

    public LivroResponse atualizar(Integer id, LivroRequest request) {
        var livro = findById(id);
        validarTrocaDeCategoria(livro, request);
        livro.atualizar(request);
        repository.save(livro);
        return LivroResponse.of(livro);
    }

    private void validarTrocaDeCategoria(Livro livro, LivroRequest request) {
        if (request.categoriaId() != null
            && request.categoriaId().equals(livro.getCategoria().getId())) {
            var categoria = categoriaService.findById(request.categoriaId());
            livro.setCategoria(categoria);
        }
    }

    public void deletar(Integer id) {
        validarSeLivroEmprestado(id);
        var livro = findById(id);
        repository.delete(livro);
    }

    public void validarSeLivroEmprestado(Integer id) {
        if (repository.existsByIdAndStatus(id, INDISPONIVEL)) {
            throw new ValidacaoException("Não é possível excluír ou emprestar livros com empréstimos em aberto.");
        }
    }

    public boolean validarLivrosDentroDaCategoria(Categoria categoria) {
        return repository.existsByStatusAndCategoria(INDISPONIVEL, categoria);
    }

    public Map<Integer, String> buscarSugestaoLivroPorCategoria(Map<Integer, Integer> categoriaMaisVistaPorUsuario) {
        var categoriasId = categoriaMaisVistaPorUsuario.values().stream().toList();
        var livros = repository.findLivrosPorCategoria(categoriasId);
        return categoriaMaisVistaPorUsuario.entrySet().stream()
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                userCategoria -> {
                    var livrosDaCategoria = livros.stream()
                        .filter(livro -> livro.getCategoria().getId().equals(userCategoria.getValue()))
                        .toList();
                    var livroAleatorio = livrosDaCategoria.get(new Random().nextInt(livrosDaCategoria.size()));
                    return livroAleatorio.getTitulo();
                }
            ));
    }
}
