package com.gate.api_portal_nova_sat_trainning.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gate.api_portal_nova_sat_trainning.entity.Card;

@Repository
public interface CardRepository extends JpaRepository<Card, Long> {

    Optional<Card> findByUsuarioId(Long usuarioId);

}
