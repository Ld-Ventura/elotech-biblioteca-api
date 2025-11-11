package com.teste.elotech.modulos.usuario.controller;

import com.teste.elotech.config.dto.PageRequest;
import com.teste.elotech.modulos.usuario.controller.contract.IUsuarioController;
import com.teste.elotech.modulos.usuario.dto.UsuarioFiltros;
import com.teste.elotech.modulos.usuario.dto.UsuarioRequest;
import com.teste.elotech.modulos.usuario.dto.UsuarioResponse;
import com.teste.elotech.modulos.usuario.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("api/usuario")
public class UsuarioController implements IUsuarioController {

    private final UsuarioService service;

    @Override
    public Page<UsuarioResponse> listarTodosUsuarios(PageRequest pageRequest, UsuarioFiltros filtros) {
        return service.listarTodosUsuarios(pageRequest, filtros);
    }

    @Override
    public UsuarioResponse salvarUsuario(@RequestBody @Validated UsuarioRequest request) {
        return service.salvarUsuario(request);
    }

    @Override
    public UsuarioResponse getUsuario(@RequestParam Integer id) {
        return service.getUsuario(id);
    }

    @Override
    public UsuarioResponse atualizarUsuario(@PathVariable Integer id,
                                            @RequestBody UsuarioRequest request) {
        return service.atualizarUsuario(id, request);
    }

    @Override
    public void deletarUsuario(@PathVariable Integer id) {
        service.deletarUsuario(id);
    }
}
