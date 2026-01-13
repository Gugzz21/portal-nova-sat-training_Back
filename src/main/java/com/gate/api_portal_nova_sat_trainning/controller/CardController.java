package com.gate.api_portal_nova_sat_trainning.controller;

import com.gate.api_portal_nova_sat_trainning.dto.request.CardDtoRequest;
import com.gate.api_portal_nova_sat_trainning.dto.response.CardDtoResponse;
import com.gate.api_portal_nova_sat_trainning.service.CardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/card")
@CrossOrigin(origins = "*")
@Tag(name = "Card", description = "API para o gerenciamento de Cards Informativos")
public class CardController {

    @Autowired
    private CardService cardService;

    @GetMapping("/listar")
    @Operation(summary = "Listar cards", description = "Retorna todos os cards cadastrados.")
    public ResponseEntity<List<CardDtoResponse>> listarCards() {
        return ResponseEntity.ok(cardService.listarCards());
    }

    @GetMapping("/listarPorId/{id}")
    @Operation(summary = "Listar card por ID", description = "Busca um card pelo seu ID.")
    public ResponseEntity<CardDtoResponse> listarPorId(@PathVariable("id") Long id) {
        CardDtoResponse card = cardService.listarPorId(id);
        return ResponseEntity.ok(card);
    }

    @PostMapping("/criar")
    @Operation(summary = "Criar novo card", description = "Cria um novo card.")
    public ResponseEntity<CardDtoResponse> criarCard(@Valid @RequestBody CardDtoRequest cardDtoRequest) {
        CardDtoResponse novoCard = cardService.criarCard(cardDtoRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoCard);
    }

    @PutMapping("/atualizar/{id}")
    @Operation(summary = "Atualizar card", description = "Atualiza os dados de um card pelo ID.")
    public ResponseEntity<CardDtoResponse> atualizarCard(
            @PathVariable("id") Long id,
            @Valid @RequestBody CardDtoRequest cardDtoRequest) {
        CardDtoResponse cardAtualizado = cardService.atualizarCard(id, cardDtoRequest);
        return ResponseEntity.ok(cardAtualizado);
    }

    @DeleteMapping("/deletar/{id}")
    @Operation(summary = "Deletar card", description = "Deleta fisicamente um card do sistema.")
    public ResponseEntity<Void> deletarCard(@PathVariable("id") Long id) {
        cardService.deletarCard(id);
        return ResponseEntity.noContent().build();
    }
}
