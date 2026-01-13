package com.gate.api_portal_nova_sat_trainning.service;

import com.gate.api_portal_nova_sat_trainning.dto.request.CardDtoRequest;
import com.gate.api_portal_nova_sat_trainning.dto.response.CardDtoResponse;
import com.gate.api_portal_nova_sat_trainning.entity.Card;
import com.gate.api_portal_nova_sat_trainning.repository.CardRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CardService {

    @Autowired
    private CardRepository cardRepository;

    private CardDtoResponse convertToDto(Card card) {
        CardDtoResponse response = new CardDtoResponse();
        response.setId(card.getId());
        response.setTitulo(card.getTitulo());
        response.setDescricao(card.getDescricao());
        response.setImagem(card.getImagem());
        response.setRole(card.getRole());
        return response;
    }

    private Card convertToEntity(CardDtoRequest request) {
        Card card = new Card();
        card.setTitulo(request.getTitulo());
        card.setDescricao(request.getDescricao());
        card.setImagem(request.getImagem());
        card.setRole(request.getRole());
        return card;
    }

    @Transactional
    public CardDtoResponse criarCard(CardDtoRequest request) {
        Card card = convertToEntity(request);
        Card savedCard = cardRepository.save(card);
        return convertToDto(savedCard);
    }

    @Transactional(readOnly = true)
    public List<CardDtoResponse> listarCards() {
        return cardRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public CardDtoResponse listarPorId(Long id) {
        Card card = cardRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Card com ID " + id + " não encontrado."));
        return convertToDto(card);
    }

    @Transactional
    public CardDtoResponse atualizarCard(Long id, CardDtoRequest request) {
        Card card = cardRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Card com ID " + id + " não encontrado para atualização."));
        
        card.setTitulo(request.getTitulo());
        card.setDescricao(request.getDescricao());
        card.setImagem(request.getImagem());
        if (request.getRole() != null) {
            card.setRole(request.getRole());
        }

        Card updatedCard = cardRepository.save(card);
        return convertToDto(updatedCard);
    }

    @Transactional
    public void deletarCard(Long id) {
        if (!cardRepository.existsById(id)) {
            throw new EntityNotFoundException("Card com ID " + id + " não encontrado para deleção.");
        }
        cardRepository.deleteById(id);
    }
}
