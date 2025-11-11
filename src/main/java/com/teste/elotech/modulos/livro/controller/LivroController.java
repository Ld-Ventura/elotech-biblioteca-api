package com.teste.elotech.modulos.livro.controller;

import com.teste.elotech.config.dto.PageRequest;
import com.teste.elotech.modulos.livro.controller.contract.ILivroController;
import com.teste.elotech.modulos.livro.dto.LivroFiltros;
import com.teste.elotech.modulos.livro.dto.LivroRequest;
import com.teste.elotech.modulos.livro.dto.LivroResponse;
import com.teste.elotech.modulos.livro.service.LivroService;
import com.teste.elotech.modulos.usuario.dto.UsuarioFiltros;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/livro")
public class LivroController implements ILivroController {

    private final LivroService service;

    @Override
    public Page<LivroResponse> listarTodosLivros(PageRequest pageRequest, LivroFiltros filtros) {
        return service.listarTodosLivros(pageRequest, filtros);
    }

    @Override
    public LivroResponse salvarLivro(@RequestBody @Validated LivroRequest request) {
        return service.salvarLivro(request);
    }

    @Override
    public LivroResponse getLivro(@RequestParam Integer id) {
        return service.getLivro(id);
    }

    @Override
    public LivroResponse atualizarLivro(@PathVariable Integer id,
                                        @RequestBody LivroRequest request) {
        return service.atualizar(id, request);
    }

    @Override
    public void deletarLivro(@PathVariable Integer id) {
        service.deletar(id);
    }
}
