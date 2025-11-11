package com.teste.elotech.modulos.usuario.service;

import com.teste.elotech.config.dto.PageRequest;
import com.teste.elotech.modulos.comum.exceptions.NotFoundException;
import com.teste.elotech.modulos.comum.exceptions.ValidacaoException;
import com.teste.elotech.modulos.emprestimo.service.EmprestimoService;
import com.teste.elotech.modulos.usuario.dto.UsuarioFiltros;
import com.teste.elotech.modulos.usuario.dto.UsuarioRequest;
import com.teste.elotech.modulos.usuario.dto.UsuarioResponse;
import com.teste.elotech.modulos.usuario.model.Usuario;
import com.teste.elotech.modulos.usuario.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor(onConstructor_ = {@Lazy})
public class UsuarioService {

    private final UsuarioRepository repository;
    private final EmprestimoService emprestimoService;


    public Page<UsuarioResponse> listarTodosUsuarios(PageRequest pageRequest, UsuarioFiltros filtros) {
        var usuarios = repository.findUsuariosPage(pageRequest, filtros.toPredicate());
        if (filtros.buscarRecomendacoes()) {
            buscarRecomendacoes(usuarios);
        }
        return usuarios;
    }

    private void buscarRecomendacoes(Page<UsuarioResponse> usuarios) {
        var recomendacoes = emprestimoService.buscarCategoriaMaisFrequente(usuarios.getContent()
            .stream()
            .map(UsuarioResponse::id).toList());

        usuarios.getContent().forEach(usuario -> {
            var recomendacao = recomendacoes.get(usuario.id());
            usuario.livroRecomendado().set(recomendacao);
        });
    }


    public UsuarioResponse salvarUsuario(UsuarioRequest request) {
        var usuario = repository.save(Usuario.of(request));
        return UsuarioResponse.of(usuario);
    }

    public UsuarioResponse getUsuario(Integer id) {
        var usuario = findById(id);
        return UsuarioResponse.of(usuario);
    }

    public Usuario findById(Integer id) {
        return repository.findById(id)
            .orElseThrow(() -> new NotFoundException("Usuario não encontrado."));

    }

    public UsuarioResponse atualizarUsuario(Integer id, UsuarioRequest request) {
        var usuario = findById(id);
        usuario.atualizar(request);
        repository.save(usuario);
        return UsuarioResponse.of(usuario);
    }

    public void deletarUsuario(Integer id) {
        if (emprestimoService.validarSeUsuarioPossuiEmprestimosEmAberto(id)) {
            throw new ValidacaoException("Não é possível excluir usuários com empréstimos em aberto.");
        }
        var usuario = findById(id);
        repository.delete(usuario);
    }
}
