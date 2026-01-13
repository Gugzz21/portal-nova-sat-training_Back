package com.gate.api_portal_nova_sat_trainning.repository;

import com.gate.api_portal_nova_sat_trainning.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    @Modifying
    @Transactional
    @Query("UPDATE Usuario u SET u.status = -1 WHERE u.id = :id")
    void apagarLogico(@Param("id") Long id);

    @Query("SELECT u FROM Usuario u WHERE u.status IS NULL OR u.status >= 0")
    List<Usuario> listarAtivos();

    // Override to also check status if needed, but standard findById is useful alone.
    // Custom method for actives:
    @Query("SELECT u FROM Usuario u WHERE u.id = :id AND (u.status IS NULL OR u.status >= 0)")
    Optional<Usuario> findByIdAtivo(@Param("id") Long id);

    Optional<Usuario> findByEmail(String email);
}
