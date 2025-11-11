package com.teste.elotech.modulos.categoria.controller;

import com.teste.elotech.modulos.categoria.controller.contract.ICategoriaController;
import com.teste.elotech.modulos.categoria.dto.CategoriaRequest;
import com.teste.elotech.modulos.categoria.dto.CategoriaResponse;
import com.teste.elotech.modulos.categoria.service.CategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/categoria")
public class CategoriaController implements ICategoriaController {

    private final CategoriaService service;

    @Override
    public List<CategoriaResponse> listarTodasCategorias() {
        return service.listarTodasCategorias();
    }

    @Override
    public CategoriaResponse salvarCategoria(@RequestBody @Validated CategoriaRequest request) {
        return service.salvarCategoria(request);
    }

    @Override
    public CategoriaResponse getCategoria(@RequestParam Integer id) {
        return service.getCategoria(id);
    }

    @Override
    public CategoriaResponse atualizarCategoria(@PathVariable Integer id,
                                        @RequestBody CategoriaRequest request) {
        return service.atualizar(id, request);
    }

    @Override
    public void deletarCategoria(@PathVariable Integer id) {
        service.deletar(id);
    }
}
