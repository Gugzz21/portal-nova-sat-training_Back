package com.gate.api_portal_nova_sat_trainning.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.gate.api_portal_nova_sat_trainning.entity.Usuario;

import jakarta.transaction.Transactional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    @Modifying
    @Transactional
    @Query("UPDATE Usuario u SET u.status = -1 WHERE u.id = :id")
    void apagarLogico(@Param("id") Long id);

    @Query("SELECT u FROM Usuario u WHERE u.status >= 0")
    List<Usuario> listarAtivos();

    @Query("SELECT u FROM Usuario u WHERE u.id = :id AND u.status >= 0")
    Optional<Usuario> findById(@Param("id") Integer id);

    Optional<Usuario> findByEmail(String email);
}
