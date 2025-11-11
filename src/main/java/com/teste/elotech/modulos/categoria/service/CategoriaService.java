package com.teste.elotech.modulos.categoria.service;

import com.teste.elotech.modulos.categoria.dto.CategoriaRequest;
import com.teste.elotech.modulos.categoria.dto.CategoriaResponse;
import com.teste.elotech.modulos.categoria.model.Categoria;
import com.teste.elotech.modulos.categoria.repository.CategoriaRepository;
import com.teste.elotech.modulos.comum.exceptions.NotFoundException;
import com.teste.elotech.modulos.comum.exceptions.ValidacaoException;
import com.teste.elotech.modulos.livro.service.LivroService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor(onConstructor_ = {@Lazy})
public class CategoriaService {

    private final CategoriaRepository repository;
    private final LivroService livroService;

    public Categoria findById(Integer id) {
        return repository.findById(id)
            .orElseThrow(() -> new NotFoundException("Categoria não encontrada."));

    }

    private void validarSeCategoriaJaCadastrada(String nome) {
        if(repository.existsByNomeIgnoreCase(nome)) {
            throw new ValidacaoException("Categoria já cadastrada.");
        }
    };

    public List<CategoriaResponse> listarTodasCategorias() {
        return repository.findAll()
            .stream()
            .map(CategoriaResponse::of)
            .toList();
    }

    public CategoriaResponse salvarCategoria(CategoriaRequest request) {
        validarSeCategoriaJaCadastrada(request.nome());
        var categoria = Categoria.of(request.nome());
        var categoriaSalva = repository.save(categoria);
        return CategoriaResponse.of(categoriaSalva);
    }

    public CategoriaResponse getCategoria(Integer id) {
        var categoria = findById(id);
        return CategoriaResponse.of(categoria);
    }

    public CategoriaResponse atualizar(Integer id, CategoriaRequest request) {
        validarSeCategoriaJaCadastrada(request.nome());
        var categoria = findById(id);
        categoria.atualizar(request);
        var categoriaSalva = repository.save(categoria);
        return CategoriaResponse.of(categoriaSalva);
    }

    public void deletar(Integer id) {
        var categoria = findById(id);
       if (livroService.validarLivrosDentroDaCategoria(categoria)) {
           throw new ValidacaoException(
               "Não é possivel excluir uma categoria que possua livros com empréstimos em aberto."
           );
       }
       repository.delete(categoria);
    }
}
