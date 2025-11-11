package com.teste.elotech.modulos.usuario.repository;

import com.teste.elotech.modulos.usuario.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer>, UsuarioRepositoryCustom {

}
