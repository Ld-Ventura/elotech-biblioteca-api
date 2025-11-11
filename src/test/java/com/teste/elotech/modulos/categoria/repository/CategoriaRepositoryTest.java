package com.teste.elotech.modulos.categoria.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Sql(scripts = {
    "classpath:/scripts/initialData.sql"})
@DataJpaTest
@ActiveProfiles("test")
class CategoriaRepositoryTest {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Test
    void existsByNomeIgnoreCase_deveRetornarTrueParaCategoriaExistente_quandoChamado() {
        assertTrue(categoriaRepository.existsByNomeIgnoreCase("Romance"));
    }

    @Test
    void existsByNomeIgnoreCase_deveRetornarFalseParaCategoriaNaoExistente_quandoChamado() {
        assertFalse(categoriaRepository.existsByNomeIgnoreCase("Não Existe"));
    }
}
