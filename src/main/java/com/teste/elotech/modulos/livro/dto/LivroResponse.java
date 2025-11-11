package com.teste.elotech.modulos.livro.dto;

import com.teste.elotech.modulos.googleBooks.dto.GoogleBooksResponse;
import com.teste.elotech.modulos.livro.model.Livro;

import java.util.List;
import java.util.Optional;

import static com.teste.elotech.modulos.comum.utils.StringUtils.localDateToString;
import static java.util.Collections.emptyList;

public record LivroResponse(
    Integer id,
    String titulo,
    String autor,
    String isbn,
    String dataPublicacao,
    Integer categoriaId,
    String categoriaNome,
    String status
) {

    public static List<LivroResponse> of(List<Livro> livros) {
        return livros
            .stream()
            .map(LivroResponse::of)
            .toList();
    }

    public static LivroResponse of(Livro livro) {
        return new LivroResponse(
            livro.getId(),
            livro.getTitulo(),
            livro.getAutor(),
            livro.getIsbn(),
            localDateToString(livro.getDataPublicacao()),
            livro.getCategoria().getId(),
            livro.getCategoria().getNome(),
            livro.getStatus().getDescricao()
        );
    }
    
    public static List<LivroResponse> of(GoogleBooksResponse response) {
        return response.getItems().stream()
            .map(item -> new LivroResponse(
                null,
                item.getVolumeInfo().getTitle(),
                Optional.ofNullable(item.getVolumeInfo().getAuthors())
                    .map(autores -> String.join(", ", autores))
                    .orElse(null),
                item.getVolumeInfo().getIndustryIdentifiers().stream()
                    .filter(id -> "ISBN_13".equals(id.getType()))
                    .map(GoogleBooksResponse.IndustryIdentifier::getIdentifier)
                    .findFirst()
                    .orElse(null),
                item.getVolumeInfo().getPublishedDate(),
                null,
                Optional.ofNullable(item.getVolumeInfo().getCategories())
                    .map(categorias -> String.join(", ", categorias))
                    .orElse(null),
                null
            ))
            .toList();
    }
}
