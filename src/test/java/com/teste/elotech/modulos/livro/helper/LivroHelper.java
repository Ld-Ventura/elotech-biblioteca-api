package com.teste.elotech.modulos.livro.helper;

import com.teste.elotech.modulos.categoria.model.Categoria;
import com.teste.elotech.modulos.comum.enums.EStausLivro;
import com.teste.elotech.modulos.googleBooks.dto.GoogleBooksResponse;
import com.teste.elotech.modulos.livro.dto.LivroFiltros;
import com.teste.elotech.modulos.livro.dto.LivroRequest;
import com.teste.elotech.modulos.livro.dto.LivroResponse;
import com.teste.elotech.modulos.livro.model.Livro;

import java.time.LocalDate;
import java.util.List;

public class LivroHelper {

    public static Livro umLivro() {
        return Livro.builder()
            .id(1)
            .titulo("Clean Code")
            .autor("Robert C. Martin")
            .isbn("9780132350884")
            .dataPublicacao(LocalDate.of(2008, 8, 1))
            .status(EStausLivro.DISPONIVEL)
            .categoria(new Categoria())
            .build();
    }

    public static Livro outroLivro() {
        return Livro.builder()
            .id(2)
            .titulo("Design Patterns")
            .autor("Gang of Four")
            .isbn("9780201633610")
            .dataPublicacao(LocalDate.of(1994, 10, 31))
            .status(EStausLivro.DISPONIVEL)
            .categoria(new Categoria())
            .build();
    }

    public static LivroRequest umLivroRequest() {
        return new LivroRequest(
            "Clean Code",
            "Robert C. Martin",
            "9780132350884",
            LocalDate.of(2008, 8, 1),
            1
        );
    }

    public static LivroRequest outroLivroRequest() {
        return new LivroRequest(
            "Design Patterns",
            "Gang of Four",
            "9780201633610",
            LocalDate.of(1994, 10, 31),
            2
        );
    }

    public static GoogleBooksResponse umGoogleBooksResponse() {
        var volumeInfo = new GoogleBooksResponse.VolumeInfo();
        volumeInfo.setTitle("Clean Code");
        volumeInfo.setAuthors(List.of("Robert C. Martin"));
        volumeInfo.setCategories(List.of("Programming"));
        volumeInfo.setPublishedDate("01/08/1965");

        var identifier = new GoogleBooksResponse.IndustryIdentifier();
        identifier.setType("ISBN_13");
        identifier.setIdentifier("9780132350884");
        volumeInfo.setIndustryIdentifiers(List.of(identifier));

        var item = new GoogleBooksResponse.Item();
        item.setVolumeInfo(volumeInfo);

        var response = new GoogleBooksResponse();
        response.setItems(List.of(item));

        return response;
    }

    public static LivroFiltros umLivroFiltro() {
        return new LivroFiltros(
            "Clean Code",
            "Robert C. Martin",
            "9780132350884",
            LocalDate.of(2020, 4, 23),
            LocalDate.of(2020, 8, 26),
            EStausLivro.DISPONIVEL.name(),
            1
        );
    }

    public static LivroResponse umLivroResponse() {
        return new LivroResponse(
            1,
            "Clean Code",
            "Robert C. Martin",
            "9780132350884",
            "01/08/2008",
            1,
            "Programação",
            EStausLivro.DISPONIVEL.name()
        );
    }
}
